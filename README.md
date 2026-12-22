# JavaCPP Presets for FlashInfer (`org.bytedeco:flashinfer-java:0.7.8-1.5.14`)

[![Maven group](https://img.shields.io/badge/org.bytedeco-flashinfer--java-blue)](https://github.com/mullerhai/flashinfer-java)
[![Release](https://img.shields.io/badge/version-0.7.8--1.5.14-brightgreen)](https://github.com/mullerhai/flashinfer-java)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

JavaCPP / JNI bindings for **FlashInfer 0.7.8** — a Python-free C++/CUDA/LibTorch bridge that
exposes FlashInfer's high-performance attention, GEMM, MoE, quantization and sampling kernels to
Java, together with a generated 3,901-class Java API inventory covering 3,858+ upstream C++
declarations.

The transitive release is **`0.7.8-1.5.14`** (formal release, no `-SNAPSHOT`), published under
the `org.bytedeco` group and split into **two JARs**:

| Artifact | Size | Contents |
| --- | --- | --- |
| `org.bytedeco:flashinfer-java:0.7.8-1.5.14` | 4.4 MB | Java glue layer: `ai.flashinfer.FlashInfer`, `FlashInferOps`, `QwenModel`, 3,901 generated `ai.flashinfer.generated.*` classes, bundled C++/CUDA headers and inventory generator tools |
| `org.bytedeco:flashinfer-java-native:0.7.8-1.5.14:linux-x86_64` | 25.5 MB | `ai/flashinfer/linux-x86_64/libflashinfer_java.so` (41.5 MB uncompressed) plus `nvcc/*.so` helper kernels |

> **GitHub binary-size note:** `libflashinfer_java.so` is 41.5 MB (< 100 MB), but the
> corresponding classifier JAR is 25.5 MB and all `*.so` / `target/` outputs are ignored by
> Git so the repository stays source-clean. Stage the native library locally with
> `scripts/build_native.sh` (or copy a prebuilt `libflashinfer_java.so` into
> `native/lib/linux-x86_64/`) before running `mvn install`.

## Requirements

- Linux x86_64 with NVIDIA GPU (CUDA 13.2 runtime / CUDA 13.x driver)
- JDK 17+
- Maven 3.8+
- LibTorch 2.15.0+cu132 and `tvm-ffi` (for local native rebuilds; the runtime JARs
  `org.bytedeco:pytorch:2.15.0-1.5.14:linux-x86_64-gpu`, `org.bytedeco:cuda:13.5-9.29-1.5.14`
  and `org.bytedeco:openblas:0.3.34-1.5.14` are resolved by Maven)

## Repository layout

The packaged directory tree is kept **identical** to the translation workspace
(`javacpp-mini-torch-aws/flashinfer-java`):

```
.
├── pom.xml                         # parent POM, org.bytedeco:flashinfer-java-parent:0.7.8-1.5.14
├── native/
│   ├── pom.xml                     # platform classifier JAR
│   ├── include/flashinfer/         # pinned upstream FlashInfer + CUTLASS/CCCL headers
│   └── lib/linux-x86_64/           # staged libflashinfer_java.so (gitignored)
├── java/pom.xml                    # Java glue-layer JAR
├── src/
│   ├── main/cpp/                   # JNI bridge + Qwen CUDA inference + upstream kernels
│   ├── main/java/ai/flashinfer/    # FlashInfer, FlashInferOps, QwenModel, generated inventory
│   └── test/java/                  # NativeSmokeTest, UpstreamKernelBench, QwenStressTest
├── tools/                          # generate_api_inventory.cpp + API mapping tables
├── scripts/                        # build_native.sh, stage_native.sh, regenerate_inventory.sh, run-stress.sh
├── examples/                       # stress / benchmark entry points
├── docs/                           # translation notes and reports
├── CMakeLists.txt
└── LICENSE
```

## Build & install

```bash
# 1. Stage libflashinfer_java.so (either build from source or copy a prebuilt binary)
scripts/build_native.sh

# 2. Build and install both JARs into ~/.m2/repository
mvn clean install

# 3. Run the GPU stress suite (requires a local Qwen safetensors model)
scripts/run-stress.sh /home/muller/models/Qwen3-0.6B 8 1
```

Maven produces:

- `java/target/flashinfer-java-0.7.8-1.5.14.jar`
- `native/target/flashinfer-java-native-0.7.8-1.5.14-linux-x86_64.jar`

## Usage

```java
import ai.flashinfer.FlashInfer;
import ai.flashinfer.QwenModel;

System.out.println(FlashInfer.version());
System.out.println("CUDA available: " + FlashInfer.cudaAvailable());

try (QwenModel model = QwenModel.load("/path/to/Qwen3-0.6B", true, 0, 2048)) {
    System.out.println("device: " + model.device());
    String answer = model.chat("用一句话解释 FlashInfer", 32);
    System.out.println(answer);
    System.out.println("FlashInfer kernel stats: " + java.util.Arrays.toString(QwenModel.flashInferStats()));
}
```

Native loader resolution order in `NativeLibrary`:

1. `-Dflashinfer.library.path=/path/to/libflashinfer_java.so`
2. Classpath resource `/ai/flashinfer/linux-x86_64/libflashinfer_java.so` from the classifier JAR
3. `java.library.path` via `System.loadLibrary("flashinfer_java")`

## GPU stress & validation

See [examples/](examples/) and [scripts/run-stress.sh](scripts/run-stress.sh):

- `NativeSmokeTest` — version, CUDA availability, JNI attention correctness
- `UpstreamKernelBench` — eight upstream FlashInfer CUDA kernels (`mmBf16`,
  `fusedQkRmsnormRope`, `mxfp4Dequantize`, `mxfp8Dequantize`, `bmmFp8`, `mmFp8`,
  `fusedDitGateResidualLayernormGammaBeta`, `fusedDitResidualLayernormScaleShift`)
- `QwenStressTest` — 100 Chinese prompts, tokenizer UTF-8 round-trip, 8-token greedy
  generation per prompt on CUDA through the FlashInfer attention kernel

`scripts/run-stress.sh` defaults to `-XX:TieredStopAtLevel=1` (C1-only JIT) to avoid a
GraalVM JDK 25 C2 JIT crash observed when mixing LibTorch/JavaCPP native callbacks with
C2-compiled `java.lang.String` intrinsics. Override with `JAVA_OPTS="..."` if desired.

Measured on an NVIDIA GPU with the local Qwen3-0.6B safetensors model (`QwenStressTest`,
100 prompts × 8 tokens, greedy, CUDA FlashInfer attention kernel, 4 consecutive runs):
`12.10s / 12.86s / 13.32s / 24.32s`, **0 failures / 400/400 prompts**, 4.11–8.26 prompts/s.
`NativeSmokeTest` and `UpstreamKernelBench` also pass with 0 failures (3/3 C1 runs).

## License

Apache License 2.0 — see [LICENSE](LICENSE). Upstream FlashInfer headers are subject to
their original license in `native/include/flashinfer/`.
