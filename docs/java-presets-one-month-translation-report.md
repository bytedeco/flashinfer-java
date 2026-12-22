# One-Month Translation Report to the JavaCPP/bytedeco Community: Native-to-Java Bridges, JVM Stress Tests, Rust-to-Java Breakthrough, and Requests for Review

**Audience:** maintainers and contributors of `bytedeco/javacpp` and `bytedeco/javacpp-presets`  
**Component:** JVM bindings / presets / cross-language bridge generation  
**Type:** community report + feature proposal + request for review  
**Status:** report covering work performed during the past month; several items are experimental and are shared here for feedback

---

## Summary

Over the past month we ran a focused program to translate native libraries into Java in a way that is executable, testable, and usable from ordinary JVM applications. This was not an exercise in renaming APIs or generating placeholder stubs. For each target we tried to preserve the real native execution path, generate a Java surface that maps to actual exported symbols or generated C ABI functions, and then validate the result with real models, real kernels, or real production-like stress workloads.

The work can be grouped into four layers:

1. **JavaCPP-style C/C++ presets and bindings** for established native projects such as llama.cpp, whisper.cpp, stable-diffusion.cpp, PyTorch/libtorch, TensorRT, Open3D, MLX, CUTLASS, and FlashInfer.
2. **Large-scale automatic C++ → Java transpilation** for NVIDIA TensorRT-LLM and initial work around TensorRT Edge-LLM.
3. **An automatic Rust → Java route** built around Rust AST scanning, generated C ABI shims, and generated JNI/Java classes. Hugging Face `tokenizers` is the main proof point.
4. **A shared ABI IR and JNI generator** that can also serve Go (`javago`) and Scala 3 façades, with the explicit lesson that cross-language translation should happen through a stable C ABI rather than through naive source-level syntax translation.

The most important result is that most of these projects now have working **Linux native libraries plus Java glue layers**, and a meaningful subset also has **macOS arm64 native artifacts**. The platform coverage is uneven: Apple Silicon work is strong for llama.cpp, stable-diffusion.cpp, MLX, PyTorch/libtorch and several existing preset modules; CUDA-only stacks such as TensorRT-LLM, FlashInfer and CUTLASS are necessarily Linux/NVIDIA-only for their accelerated paths.

We are sharing this report because we believe parts of it may be useful to the JavaCPP ecosystem: especially the generated binding pipeline, the coarse-grained JNI design for LLM runtimes, the Rust C ABI route, and the stress-test methodology. We would also like explicit feedback from the JavaCPP maintainers about what is acceptable as a preset, what should remain external, and which artifacts or generators would be worth upstreaming.

---

## 1. Projects translated during the past month

The following table summarizes the projects we touched and their current state. “Working” below means that the Java layer calls into real native code and at least a smoke or stress path has been executed; it does not claim full upstream API parity unless explicitly stated.

| Project / target | Current implementation status | Platform status | Validation highlights |
|---|---|---|---|
| llama.cpp | JavaCPP preset with generated Java API and native CMake build | Linux and macOS arm64 artifacts/dylibs are part of the workflow | Native function surface in the thousands; known callback and borrowed-pointer issues documented |
| whisper.cpp | JavaCPP preset and demo | Native build/packaging in place | Audio-path integration validated in the repository workflow |
| stable-diffusion.cpp | JavaCPP preset with carefully pruned C API surface | macOS arm64/Metal is the main validated platform | 512×512 single-frame generation passed 6/6; 78 native methods mapped 1:1 to the exported C API |
| PyTorch / libtorch | Large JavaCPP surface, including LLM/TRL/PEFT extension work | macOS arm64 preset artifacts exist; Linux GPU paths also exercised | Full compile of 2,104 source files; 22 test classes and roughly 700 assertions passing; M8 stress suite with 109 assertions passing |
| TensorRT | JavaCPP preset with runtime/builder sample | Linux with system CUDA/TensorRT libraries | End-to-end ONNX MNIST inference sample ported to Java |
| Open3D | Same large C++ generation pipeline used later for TensorRT-LLM | Primarily Linux in our runs | Used as the first non-LLM proof that the generator handles large NVIDIA-adjacent C++ trees |
| MLX | JavaCPP-backed C ABI shim over Apple MLX core, with a Linux CUDA build variant | macOS/Apple Silicon native path plus Linux x86-64 CUDA experiments | 100-dialogue Qwen stress run: mean 707 ms, p50 700 ms, p95 790 ms at 10 generated tokens per prompt on RTX 4060 Laptop |
| CUTLASS | CUTLASS 4.2.x Java API inventory and hand-targeted real op stress harness | Linux x86-64 with NVIDIA GPU | 49 API families, 839 declarations, 7,341 inventory symbols; 1,000 kernel launches; up to 19.79× versus a Java CPU baseline |
| FlashInfer | C++/CUDA attention bridge, generated Java inventory, native tokenizer and Qwen generation in C++ | Linux with CUDA 13.2/libtorch 2.15; macOS can build the API surface but `cudaAvailable()` is false | 3,858 generated public C++ declarations; 100 distinct Chinese prompts; 100 real generations with 0 failures; ~6.05 prompts/s with 8 generated tokens each |
| TensorRT-LLM | Fully generated C++ → Java JNI binding from headers and exported symbols | Linux x86-64, CUDA 13.2; no macOS path because the upstream stack is CUDA/NVIDIA-only | 5,451 Java classes, 7 JNI shared libraries, real batched Qwen3-0.6B inference at 183.4–229.5 tok/s |
| TensorRT Edge-LLM | Java-side runtime/benchmark surface prototyped alongside TensorRT-LLM | Linux/NVIDIA edge or workstation targets | Advanced benchmark class covers plugin loading, CUDA streams, runtime options, decode/batch throughput; still earlier than the TensorRT-LLM binding |
| Hugging Face `tokenizers` (Rust) | Fully generated Rust → C ABI → JNI → Java binding; 145 generated classes and 522 exported C ABI functions | Linux x86-64 verified; source design is cross-platform | 119 generated classes OK / 0 FAIL in all-class stress; real BPE training on 8 MiB / 17,305 documents; Java wrapper path up to ~209k encodes/s in a same-input benchmark |
| LocalAI control-plane study | Architecture study and C ABI bridge path (`javago` / `javarust` / Scala 3) | Design and partial C ABI demo; not a claim of full LocalAI source translation | Defined the practical route: rewrite control plane in Java/Scala, keep inference backends native, bridge through stable C ABI |
| Go C ABI demo | Small end-to-end Go → C shared library → JNI/Java/Scala path | Linux demo | Demonstrates `go build -buildmode=c-shared` and generator reuse |
| Rust C ABI demo | `cdylib` + `cbindgen` + generator | Linux demo | Serves as the generic `javarust` template before the full `tokenizers` integration |

A more honest way to summarize the platform status is:

- **Linux native + Java glue:** broadly implemented, including all CUDA-dependent work.
- **macOS native:** implemented for several Apple-compatible projects, especially stable-diffusion.cpp, llama.cpp, PyTorch/libtorch, MLX and preset packaging examples.
- **macOS for CUDA stacks:** not applicable to TensorRT-LLM, FlashInfer CUDA kernels, and CUTLASS CUDA kernels; we expose safe API/configuration surfaces where possible, but actual accelerated execution requires Linux NVIDIA hardware.
- **Windows:** not part of the verified matrix this month. The generated C ABI design is portable, but no Windows classifier artifacts were validated.

---

## 2. Stress-test results

### 2.1 TensorRT-LLM: real batched inference through JVM → JNI → C++ → TensorRT

The TensorRT-LLM binding was exercised with a real Qwen3-0.6B TensorRT-LLM engine on an RTX 4060 Laptop GPU with 8 GB VRAM.

Setup:

| Item | Value |
|---|---|
| Upstream version | TensorRT-LLM 1.2.1 |
| Model | Qwen3-0.6B |
| GPU | RTX 4060 Laptop, 8 GB |
| Engine settings | `max_seq_len=2048`, `tokens_per_block=32`, paged KV cache |
| KV cache budget | about 5.58 GiB |
| Runtime path | JVM → JNI → C++ → TensorRT |
| Generated Java classes | 5,451 in `org.bytedeco.tensorrt_llm.*` |
| JNI libraries | 7 (`Runtime`, `Plugins`, `Common`, `BatchManager`, `Executor`, `Kernels`, `Layers`) |
| Java JAR | about 6.3 MB |
| Native JAR | about 586 MB including JNI libraries and `libtensorrt_llm.so` |

Stress results with 64 generated tokens per request:

| Workload | Requests | Concurrency | Result | Throughput | p50 / p99 latency |
|---|---:|---:|---|---:|---|
| Smoke | 8 | 2 | 8/8 passed, 0 failed | 229.5 tok/s | 834 ms / 1,422 ms |
| Medium | 64 | 8 | 64/64 passed, 0 failed | 183.4 tok/s | 25.2 s / 48.8 s |

The throughput reduction from 229.5 to 183.4 tok/s at concurrency 8 is attributed primarily to KV-cache capacity pressure on the 8 GB GPU, not to JNI marshalling. The JNI boundary is coarse-grained: request/response batches, tensors and configuration objects cross the boundary; individual decode tokens do not cause per-token Java ↔ C++ transitions.

We consider this one of the strongest evidence points that generated bindings can support production-shaped inference rather than only toy smoke tests.

### 2.2 CUTLASS: full API inventory plus real kernel execution

The CUTLASS bridge was validated with a full API/operator stress report on an NVIDIA GeForce RTX 4060 Laptop GPU, compute capability 8.9.

Summary:

- 49 API families
- 839 API declarations
- 7,341 inventory symbols from 766 headers
- 1,000 kernel launches
- maximum absolute error: about `4.945e-4`
- maximum observed speedup versus the Java CPU baseline: 19.79×

Representative operator results:

| Operator case | Cases | CUTLASS time | Java CPU time | Speedup | Max abs error |
|---|---:|---:|---:|---:|---:|
| SGEMM | 800 | 677.218 ms | 2,565.778 ms | 3.79× | `5.42e-7` |
| HGEMM | 50 | 13.569 ms | 235.601 ms | 17.36× | `4.95e-4` |
| Batched SGEMM | 50 | 12.394 ms | 245.287 ms | 19.79× | `2.18e-7` |
| GEMV via SGEMM | 50 | 18.664 ms | 106.724 ms | 5.72× | `4.63e-7` |
| Rank-K via SGEMM | 50 | 14.714 ms | 272.765 ms | 18.54× | `3.47e-6` |

This is not a claim that every CUTLASS template is exposed as an idiomatic Java generic. It is a claim that the generated inventory and selected real operators can be invoked from Java and produce numerically credible results at native speed.

### 2.3 FlashInfer: generated declaration inventory, native tokenizer, and 100 real Qwen generations

FlashInfer was translated into a Java/C++ bridge with:

- one native shared library containing the CUDA/JNI bridge,
- native attention kernels in C++/CUDA,
- native Hugging Face tokenizer support through the locally built tokenizers C ABI,
- Qwen3 model loading and generation in C++ with libtorch,
- a machine-generated inventory of 3,858 public C++ declarations from pinned headers,
- a Java stress runner containing 100 distinct Chinese prompts.

Validation on RTX 4060 Laptop with Qwen3-0.6B:

- native attention JNI smoke test passed,
- tokenizer round-trip passed for 100 distinct Chinese prompts,
- 100 real Qwen generations completed,
- 0 failures,
- total time 16.52 s,
- about 6.05 prompts/s at 8 generated tokens per prompt.

The Linux build used CUDA 13.2 and libtorch 2.15.0+cu132. On macOS the CMake project can configure without CUDA and the Java API can report `FlashInfer.cudaAvailable() == false`, but actual CUDA kernel execution and CUDA Qwen inference are not possible there.

### 2.4 Hugging Face `tokenizers`: generated Rust bindings and real native training

The Rust `tokenizers` binding is not a hand-written wrapper around a single `Tokenizer` facade. It was produced by:

```text
Rust source
  → rust-api-scanner
  → C ABI header + Rust cdylib shim
  → JNI C++ + Java classes + Scala façade
  → Java glue JAR + platform native JAR
```

Build summary:

```text
pipeline: 146 types scanned, 145 classes emitted, 522 C functions
```

Artifacts:

- Java glue JAR: `org.bytedeco:tokenizers:0.22.1-1.5.14`
- Linux native JAR: `org.bytedeco:tokenizers-native:0.22.1-1.5.14-linux-x86_64`
- native bridge class auto-loads its library from a static initializer

Generated-class stress result:

```text
119 OK classes
0 FAIL classes
```

In a broader method-level stress run across generated classes, we also observed `693 ok / 0 failed / 73 skipped` in one generated build and `386 ok / 0 failed / 28 skipped` in another build layout. The skip count is not hidden failure: it corresponds to APIs that require special inputs, stateful builder sequences, or mappings intentionally not exercised by the generic reflective harness.

Real native BPE training stress:

| Item | Result |
|---|---:|
| Corpus documents | 17,305 |
| Corpus bytes | 8,399,313 |
| Native BPE training time | 27.45 s |
| Throughput | about 2,343 docs/s |
| Final vocabulary | 1,258 |
| Character coverage | 100% |
| Exported tokenizer JSON | 68,093 bytes |
| Reload / roundtrip | passed |
| PyTorch embedding forward | `[8,5] → [8,5,128]`, mean `0.160021` |

Same-input Java versus native Rust parity benchmark:

```text
RUST_PARITY  2000 encodes in 0.023s =  88,723 enc/s, 2,278,400 tok/s
JAVA_RAW     2000 encodes in 0.017s = 118,650 enc/s, 2,380,600 tok/s
JAVA_WRAPPER 2000 encodes in 0.010s = 209,502 enc/s, 4,203,439 tok/s
JAVA_BATCH   2000 encodes in 0.011s = 186,431 enc/s
```

We want to be careful with interpretation. This does **not** mean that Java is generally faster than Rust. The benchmark is small per call: the optimized Java wrapper reduces per-call allocation and can use batching semantics that the simple Rust example does not. A hot-path breakdown shows that the dominant cost is still the Rust tokenizer core itself, roughly 10–11 µs per single-item encode in this environment; JNI transition and UTF-8 conversion are not the main bottleneck.

Steady-state throughput also showed a large difference between per-item and packed batch paths:

```text
JAVA_STEADY best≈82,447 median≈80,724 enc/s
JAVA_BATCH  best≈81,587 median≈75,820 enc/s
JAVA_PACKED best≈25,811,780 median≈25,559,432 enc/s
```

The packed path performs one native call for the whole batch and avoids per-sample `Encoding` object creation and destruction.

### 2.5 PyTorch/libtorch: large Java surface and enterprise-style stress testing

The PyTorch/libtorch work included a large generated Java surface and an enterprise training extension. The M8 preflight and stress report records:

- full compile of `llm + rl`, 2,104 source files, 0 errors,
- `mvn -pl pytorch install` build success without `mvn clean` (important because `mvn clean` destroys the prebuilt native tree),
- 22 test classes passing,
- roughly 700 assertions,
- M8 stress matrix: 109 assertions passing,
- 9 PEFT variants across batch sizes `{1, 2, 4, 8, 16, 32, 64}`, all passing,
- merge/unmerge roundtrip maximum relative error `7.1e-8`,
- 27 LoRA-family aliases verified to inject nonzero trainable parameters.

The stress test discovered and fixed real bugs, including:

- a `PeftWarning` object that was constructed and discarded, making all downgrade warnings ineffective,
- 27 aliases that injected zero adapter parameters in the production distribution path,
- `wrapModelWithTuner` returning an empty adapter for unknown families,
- missing `AdapterRegistry`, `AdapterCapabilities`, and `AdapterFactory` delivery artifacts.

This is relevant to the JavaCPP discussion because it demonstrates why generated binding work needs semantic stress tests, not only compile/link tests.

### 2.6 MLX

The MLX Java bridge uses a C ABI shim over Apple MLX core. We also experimented with a Linux CUDA-enabled build (`MLX_BUILD_CUDA=ON`) and a Java `QwenMlx` path that defaults to GPU on Linux.

The latest 100-dialogue stress run on RTX 4060 Laptop completed with:

- mean 707 ms per prompt,
- p50 700 ms,
- p95 790 ms,
- 10 generated tokens per prompt.

### 2.7 stable-diffusion.cpp and llama.cpp

The stable-diffusion.cpp preset maps 78 native methods 1:1 to the selected exported C API. The validated platform is macOS arm64 with Metal, including a 512×512 single-frame generation check reported as 6/6 passing. This project also produced some of the most important JavaCPP lifecycle lessons:

- JavaCPP callbacks are weakly referenced, so callback objects must be kept in static fields.
- Exceptions thrown from callbacks can become C++ exceptions and terminate the process; callbacks must swallow exceptions.
- The upstream stable-diffusion.cpp header contains internal symbols that should not be translated; using a curated C API reduced the native method count from a would-be 165 to 78.

The llama.cpp preset has a native function surface over 1,000 methods and demonstrated additional JavaCPP-specific issues such as borrowed buffers from `llama_batch_get_one`, missing NUL terminators from `strncpy`, enum shadow instances returned from native code, and callback-by-value limitations.

---

## 3. Technical highlights

### 3.1 Direct in-process binding, not process wrappers

For TensorRT-LLM and FlashInfer especially, the Java API is not a CLI wrapper, REST client, or `ProcessBuilder` around a Python server. Java calls native libraries in-process. That gives:

- no HTTP hop,
- no JSON tensor serialization,
- no duplicated process memory,
- direct pointer access to device/host buffers,
- deterministic cleanup through JavaCPP `Pointer` scopes and `close()`,
- access to the full C++ runtime surface when generated bindings are complete enough.

### 3.2 Coarse-grained JNI boundaries for LLM decode loops

The TensorRT-LLM binding deliberately avoids per-token JNI calls. Requests, responses, tensors and configuration objects cross the boundary as batches. This is essential: a design that calls JNI once per generated token would waste most of the benefit of native inference.

The KV cache subsystem is a good example of why shallow wrappers are insufficient. The generated surface includes real block manager and KV cache manager operations such as block reuse, block lookup, context block lookup, host offload and reuse statistics. `getNumReusedBlocks()` returns the actual upstream counter; it is not a Java-side guess.

### 3.3 A compiler-style generation pipeline

For large C++ targets the pipeline is:

```text
C++ headers + exported symbols
  → header parsing / namespace and type resolution
  → JavaCPP preset generation (type maps, scoped aliases, STL maps)
  → Java class generation
  → JNI C++ generation
  → native compile and link
  → platform classifier JAR packaging
```

For TensorRT-LLM this produced 5,451 Java classes and 7 JNI libraries. The same general approach was first applied to Open3D, showing it was not a one-off hack for one repository.

### 3.4 Rust → Java without pretending Rust is C++

The Rust route is different. JavaCPP’s parser is designed for C/C++ headers, not Rust lifetimes, traits, generics, macros or ownership semantics. Instead of attempting naive Rust source translation, we used:

```text
Rust crate
  → rust-api-scanner (Rust AST + Cargo metadata)
  → stable C ABI shim with cbindgen
  → ABI IR
  → JNI C++ glue + Java native classes + Scala 3 façade
  → native classifier JAR
```

The scanner is not hardcoded to `tokenizers`. It handles public methods in `impl` blocks, generic `impl` with lifetimes/type parameters, conversion-style generic parameters such as `AsRef<Path>`, `AsRef<[u8]>`, `AsRef<str>` and `Into<EncodeInput>`, `Result<T>` / `Option<T>` returns, borrowed slice parameters and returns, `Deref` delegation (for example `Tokenizer` inheriting `TokenizerImpl` methods), and `#[cfg(...)]` gating.

This is, in our view, the main breakthrough of the month: not “translate Rust syntax into Java syntax”, but “derive a stable C ABI from Rust and generate idiomatic JVM bindings from that ABI”.

### 3.5 Ownership and lifetime rules are part of the generator

The Rust bridge includes explicit safety rules:

- `&mut self` builder methods map to Java `void` methods that mutate the original object through a borrowed pointer; they do not rebox or transfer ownership.
- Java-owned opaque handles have a single release path; Rust code only borrows and clones into wrappers where needed.
- consuming `self` methods save the native address locally and clear the Java `address` field before invoking Rust, preventing double destruction.
- errors and `None` are mapped to C zero values with explicit error retrieval.
- tokenizer and native JNI libraries are split into separate JARs, with native libraries published by platform classifier.

### 3.6 Platform classifier discipline

A recurring practical lesson from the JavaCPP work is that packaging correctness matters as much as binding generation:

- platform classifier JARs must be declared explicitly,
- native libraries must live in the expected jar path,
- stale `target/*.jar` files can shadow newly built native libraries,
- macOS dylibs need correct install names and `@rpath` handling,
- Linux builds need `patchelf`/RPATH equivalents,
- `mvn clean` can destroy expensive prebuilt native trees, especially for PyTorch.

We encoded these issues in repository checklists and scripts so that future AI-assisted translations do not repeat them.

---

## 4. The role of Cursor/AI-assisted development

A distinctive feature of this month’s work is that a large part of the translation, repair, and verification loop was driven interactively with Cursor. The useful pattern was not “ask an AI to write a wrapper once”; it was a repeated, evidence-driven loop:

1. inspect upstream headers or Rust AST,
2. generate a minimal binding slice,
3. compile,
4. run a short lifecycle test,
5. classify the failure (parser issue, symbol mismatch, callback lifetime, buffer ownership, packaging, linker/RPATH, numerical mismatch),
6. patch the generator or preset,
7. rerun until the stage gate passes,
8. only then expand API coverage,
9. finish with a real-model or production-like stress test.

This produced several characteristics worth calling out:

- **Generator-first work:** when the same class of error appeared in multiple bindings, the fix was made in the generator or in shared scripts, not by hand-editing hundreds of Java files.
- **Stage gates:** compilation, symbol resolution, native load, lifecycle, functional correctness, and stress testing were treated as separate gates. A later stage was not attempted while an earlier stage was failing.
- **Fast failure triage:** a knowledge base of error-message → root-cause mappings accumulated quickly, covering JavaCPP callbacks, enum shadow instances, borrowed pointers, `UnsatisfiedLinkError`, stale jars, `install_name_tool`/`@rpath`, `patchelf`, and macOS bash 3.2 restrictions.
- **Semantic regression discovery:** AI-assisted stress suites found issues that pure generated-binding checks missed, such as zero-parameter LoRA aliases and incorrect trainer wrapper casts that caused native SIGSEGV.
- **Documentation as executable memory:** each hard-won lesson was written back into checklists, convention files, and scripts, so subsequent translation tasks started from prior failures rather than rediscovering them.
- **Cross-language unification:** the same ABI IR idea is now used to reason about C/C++, Rust and Go, with Scala 3 as a façade layer rather than a separate JNI implementation.

The limitation is equally important: AI-assisted generation is reliable only when it is anchored to compiler output, native symbols, and runtime evidence. Without those feedback signals, it can easily generate plausible-looking but meaningless bindings. Our rule became: **no API is considered implemented because it compiles; it is implemented only when the real native path executes and is measured.**

---

## 5. Particular note: TensorRT-LLM and TensorRT Edge-LLM

TensorRT-LLM was the largest and most technically demanding translation. Three architectural decisions mattered most.

### 5.1 Bind the public API layer and runtime orchestration, do not try to parse every `.cu` file

Most kernel files are compiled into `libtensorrt_llm.so` or compiled at runtime by NVRTC. Java never sees them as ordinary public symbols. Trying to make JavaCPP parse `.cu` files or the PyTorch-dependent `thop/` layer is the wrong target.

The productive layers were:

```text
Java API layer         ← generated llmapi-style surface
C++ orchestration      ← executor / runtime / models / common / batch manager
kernel / NVRTC         ← precompiled .so or C ABI shim, not JavaCPP-parsed
```

A key simplification is that the `thop/` layer’s main value to Java is obtaining a data pointer; Java can use `GpuBuffer.address()` directly and bypass much of the PyTorch dependency.

### 5.2 A stable C ABI shim is valuable when templates and C++ exceptions dominate

For the hardest boundaries, a pure C ABI shim with opaque handles and fixed-layout error structs gives:

- stable parsing (one C header instead of hundreds of template-heavy headers),
- no C++ exception propagation into the JVM,
- easier handling of abstract classes and virtual dispatch,
- fewer breakages on upstream upgrades.

This recommendation is not a rejection of JavaCPP direct binding. TensorRT itself remains a good direct JavaCPP target. TensorRT-LLM’s executor/batch-manager/runtime classes can also be generated directly where practical. The shim is for the areas where C++ templates, NVRTC, or PyTorch dependencies make direct parsing brittle.

### 5.3 The KV cache surface is the proof of depth

The generated KV cache subsystem includes `KVCacheManager`, `BlockManager` and `BaseKVCacheManager` bindings with real paged/block cache behavior: block reuse, multi-window attention, host offload and event streaming. It is not a fake high-level `generate(String)` method hiding a subprocess.

### 5.4 TensorRT Edge-LLM is promising but less complete

For TensorRT Edge-LLM we have a Java-side advanced benchmark surface that covers plugin loading, CUDA stream handling, runtime benchmark options, decode and batch throughput, and edge-engine/config validation. The engine format differs from TensorRT-LLM: Edge-LLM expects `llm.engine` plus its own `config.json`, and TensorRT-LLM `rank0.engine` cannot simply be reused.

We would describe Edge-LLM support as **prototyped and structural**, not yet at the same maturity as the TensorRT-LLM binding. Feedback from the Edge-LLM team on runtime API priorities would be valuable.

---

## 6. Particular note: Hugging Face `tokenizers`

`tokenizers` is the cleanest example of the Rust route and also the one with the strongest stress evidence.

### What works well

- Public Rust types are scanned from source rather than hand-enumerated.
- A generated C ABI gives a stable boundary for JNI and Java generation.
- The Java layer contains generated classes for the scanned API, not just a thin facade.
- Trait relationships are represented in Java.
- Real training goes through Rust BPE code, not a Java reimplementation.
- The corrected wrapper handles the `BpeTrainer` → `TrainerWrapper` conversion correctly; an earlier incorrect pointer cast that caused SIGSEGV is now fixed and covered.
- Packed batch encoding gives a very fast high-throughput path by crossing JNI once per batch.
- Lifecycle rules handle `&mut self`, consuming `self`, opaque handles and double-free avoidance.

### What is still weak

- The verified native artifact is Linux x86-64 only.
- Methods returning borrowed `&str` currently reuse a thread-local buffer; the content is overwritten by the next call. This needs a safer ownership/string-copy rule.
- Composite return types such as `&[(usize, usize)]` are copied as raw bytes plus element count; the Java API is not fully idiomatic for these cases.
- Input slices arrive as `byte[]` and are interpreted as `u32` elements in some paths; this is efficient but error-prone.
- Some generic Rust constructs and complex return types still need manual review.
- The generic reflective stress harness skips methods that need complex stateful setup; those need dedicated tests.

We are explicitly raising these limitations because a report that only shows throughput numbers would be misleading.

---

## 7. Highlights and shortcomings across the whole program

### Highlights

1. **Real native execution from Java.** The main targets are not wrappers around CLI tools; they execute native code in-process.
2. **Scale.** TensorRT-LLM reached 5,451 generated Java classes; FlashInfer generated 3,858 declaration classes; CUTLASS inventoried 7,341 symbols; `tokenizers` emitted 145 classes and 522 C ABI functions.
3. **Real stress tests.** We used real Qwen engines, 100-prompt Chinese stress sets, 8 MiB training corpora, 1,000 CUTLASS kernel launches, and 109 PyTorch PEFT assertions.
4. **Coarse-grained JNI.** The LLM paths avoid per-token marshalling.
5. **Cross-language architecture.** Rust and Go are handled through C ABI + ABI IR + JNI generation rather than impossible source-level syntax translation.
6. **Reusable failure knowledge.** Errors, fixes, and platform packaging rules were captured in checklists and scripts so AI-assisted work becomes cumulative.
7. ** linux/macOS coverage where it makes sense.** CUDA-only paths are honestly marked as unavailable rather than falsely claimed cross-platform.

### Shortcomings

1. **Platform coverage is incomplete.** Linux is strong; macOS is partial; Windows is not validated.
2. **Some native JARs are very large.** TensorRT-LLM’s native JAR is about 586 MB, largely because it includes upstream `libtensorrt_llm.so` and JNI libraries.
3. **Upstream drift is a serious risk.** Generated bindings depend on pinned header sets and exported symbols; upstream C++ API changes can break the pipeline.
4. **Complex templates and ownership remain hard.** C++ STL/template mapping and Rust lifetimes/generics need curated rules and manual review.
5. **Some APIs are structurally present but not semantically complete.** Generated method presence is not equivalent to full behavioral parity.
6. **The packed `tokenizers` benchmark is not a universal comparison.** Its huge throughput advantage comes from batching and avoiding per-item allocations; it should not be compared against a naive single-item Rust loop.
7. **Hardware limits our LLM claims.** An 8 GB RTX 4060 Laptop caps TensorRT-LLM validation at 0.6B-class models and modest concurrency. We do not have credible 7B–70B, FP8/FP4, multi-GPU or high-concurrency numbers.
8. **Some pre-existing build issues remain.** For example, PyTorch Javadoc can fail to resolve CUDA classes when the CUDA module is not an explicit optional dependency, even though jar production succeeds.

---

## 8. What we are asking the JavaCPP/bytedeco community

1. **Review model.** Would the maintainers prefer these modules as new presets in `javacpp-presets`, as external generated-binding projects that publish Maven artifacts, or as a hybrid where only the generator and shared conventions live upstream?
2. **Generated-code policy.** Is large generated Java surface with platform classifier JARs acceptable in this repository? If yes, what level of generated-code review and reproducibility is expected?
3. **C ABI shim policy.** For template-heavy modern C++ projects, does the community prefer direct JavaCPP binding, a generated C ABI shim, or a case-by-case decision? We can provide both TensorRT-style direct bindings and TensorRT-LLM-style shim-backed bindings as examples.
4. **Rust support.** Is there interest in a `javarust`-style module that shares the ABI IR and JNI generator ideas with JavaCPP but keeps Rust ownership semantics explicit?
5. **CI.** What recommended CI matrix would be acceptable for native classifier JARs across Linux x86-64, macOS arm64, macOS x86-64 and Windows x86-64?
6. **Benchmarking.** For `tokenizers`, would a Rust parity example using the same packed-batch semantics as `JAVA_PACKED` be the accepted baseline? We want to avoid overstating Java performance.
7. **Packaging.** Are there established bytedeco conventions for very large native JARs or redist/non-redist classifier splits that we should adopt for TensorRT-LLM?
8. **Donation path.** If any part of this work is useful, what CLA/license path would be needed to donate the generators, generated bindings, and stress suites?

---

## 9. Reproducibility notes

Key environment facts for the reported runs:

- TensorRT-LLM: TensorRT-LLM 1.2.1, JavaCPP 1.5.14, CUDA 13.2, Linux x86-64, RTX 4060 Laptop 8 GB.
- FlashInfer: CUDA 13.2, libtorch 2.15.0+cu132, Linux, RTX 4060 Laptop; macOS build possible but CUDA path unavailable.
- CUTLASS: CUTLASS 4.2.x, NVIDIA RTX 4060 Laptop, compute capability 8.9.
- `tokenizers`: upstream `tokenizers` 0.22.1, JavaCPP 1.5.14, Rust cdylib C ABI, Linux x86-64.
- PyTorch: JavaCPP PyTorch 2.16.0 artifacts plus OpenBLAS for embedding stress; do not run `mvn clean` on the prebuilt native tree.

General rule: each reported number comes from a script or stress class stored alongside the binding. Where a number is approximate or environment-specific, it is marked as such in the body above.

---

## Closing

The main lesson from this month is that native-to-Java translation at scale is no longer just a parser problem. It is a combined problem of ABI design, ownership, build packaging, platform classifiers, lifecycle testing, and performance-aware API design. JavaCPP provides the right mental model for much of this, but modern C++ templates, CUDA/NVRTC stacks, and Rust ownership show that a single “parse headers and generate Java” strategy cannot cover every ecosystem.

We hope this report is useful as a concrete status update and as a proposal for deeper collaboration. We are happy to provide the generation scripts, generated sources, stress suites, failing-case logs, and reproduction steps for any of the projects above, and to adapt the work to whatever direction the JavaCPP maintainers consider most valuable.
