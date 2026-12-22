package ai.flashinfer;

import java.lang.ref.Cleaner;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Arrays;

/**
 * Qwen (Qwen2/Qwen3) decoder inference through the native libtorch bridge.
 *
 * <p>No Python runtime is involved: the tokenizer (byte-level BPE from
 * {@code tokenizer.json}) and the transformer forward pass are implemented in
 * C++ inside {@code libflashinfer_java}. Text is exchanged with the native layer
 * as UTF-8 bytes so Chinese prompts and answers round-trip exactly.
 *
 * <pre>{@code
 * try (QwenModel model = QwenModel.load("/home/muller/models/Qwen3-0.6B", true, 0, 2048)) {
 *   int[] ids = model.encode("你好，世界");
 *   String text = model.decode(model.generate(ids, 16, 0.0, 0, 1.0, 42));
 * }
 * }</pre>
 */
public final class QwenModel implements AutoCloseable {
    private static final Cleaner CLEANER = Cleaner.create();

    static {
        NativeLibrary.load();
    }

    private long handle;
    private final Cleaner.Cleanable cleanable;

    private QwenModel(long handle) {
        this.handle = handle;
        this.cleanable = CLEANER.register(this, new NativeHandle(handle));
    }

    /**
     * Loads the model and tokenizer from a HuggingFace-style directory.
     *
     * @param modelDir          directory containing config.json, tokenizer.json and *.safetensors
     * @param useCuda           prefer CUDA when libtorch and a GPU are available
     * @param deviceIndex       CUDA device ordinal
     * @param maxSequenceLength KV-cache capacity (prompt + generated tokens)
     */
    public static QwenModel load(String modelDir, boolean useCuda, int deviceIndex, int maxSequenceLength) {
        return new QwenModel(nativeLoad(modelDir, useCuda, deviceIndex, maxSequenceLength));
    }

    public static QwenModel load(String modelDir) {
        return load(modelDir, true, 0, 4096);
    }

    public boolean onCuda() { return nativeOnCuda(handle); }
    public String device() { return nativeDevice(handle); }
    public int vocabSize() { return nativeVocabSize(handle); }
    public int eosId() { return nativeEosId(handle); }

    /** Counters from the native FlashInfer CUDA attention kernel: [attentionCalls, cudaLaunches, cpuFallbacks, tokens]. */
    public static long[] flashInferStats() { return nativeFlashInferStats(); }

    /** Resets the native FlashInfer CUDA attention kernel counters. */
    public static void resetFlashInferStats() { nativeResetFlashInferStats(); }

    /** Tokenizes UTF-8 text (NFC-normalized here, byte-level BPE in C++). */
    public int[] encode(String text) {
        return nativeEncode(handle, utf8(text), false);
    }

    /** Formats a single user turn with the Qwen chat template and tokenizes it. */
    public int[] encodeChat(String userMessage) {
        return nativeEncode(handle, utf8(userMessage), true);
    }

    /** Decodes token ids to text, skipping special tokens. */
    public String decode(int[] ids) {
        return new String(nativeDecode(handle, ids), StandardCharsets.UTF_8);
    }

    /** Greedy generation from prompt ids. */
    public int[] generate(int[] prompt, int maxNewTokens) {
        return generate(prompt, maxNewTokens, 0.0, 0, 1.0, 0L);
    }

    /**
     * Generates up to {@code maxNewTokens} ids.
     *
     * @param temperature {@code <= 0} selects greedy decoding
     * @param topK        nucleus pre-filter (0 disables)
     * @param topP        nucleus probability mass (1.0 disables)
     */
    public int[] generate(int[] prompt, int maxNewTokens, double temperature, int topK, double topP, long seed) {
        return nativeGenerate(handle, prompt, maxNewTokens, temperature, topK, topP, seed);
    }

    /** Chat turn: template + generate + decode, returning the answer text. */
    public String chat(String userMessage, int maxNewTokens) {
        return chat(userMessage, maxNewTokens, 0.0, 0, 1.0, 0L);
    }

    public String chat(String userMessage, int maxNewTokens, double temperature, int topK, double topP, long seed) {
        return new String(nativeChat(handle, utf8(userMessage), maxNewTokens, temperature, topK, topP, seed),
                StandardCharsets.UTF_8);
    }

    @Override
    public void close() {
        if (handle != 0L) {
            cleanable.clean();
            handle = 0L;
        }
    }

    private static byte[] utf8(String text) {
        // The C++ tokenizer consumes NFC text; Java provides NFC without ICU.
        return Normalizer.normalize(text == null ? "" : text, Normalizer.Form.NFC)
                .getBytes(StandardCharsets.UTF_8);
    }

    private static final class NativeHandle implements Runnable {
        private long address;
        NativeHandle(long address) { this.address = address; }
        @Override public void run() {
            if (address != 0L) {
                nativeFree(address);
                address = 0L;
            }
        }
    }

    private static native long nativeLoad(String modelDir, boolean useCuda, int deviceIndex, int maxSequenceLength);
    private static native void nativeFree(long handle);
    private static native boolean nativeOnCuda(long handle);
    private static native String nativeDevice(long handle);
    private static native int[] nativeEncode(long handle, byte[] utf8, boolean chatTemplate);
    private static native byte[] nativeDecode(long handle, int[] ids);
    private static native int[] nativeGenerate(long handle, int[] prompt, int maxNewTokens,
                                               double temperature, int topK, double topP, long seed);
    private static native byte[] nativeChat(long handle, byte[] utf8, int maxNewTokens,
                                           double temperature, int topK, double topP, long seed);
    private static native int nativeVocabSize(long handle);
    private static native int nativeEosId(long handle);
    private static native void nativeResetFlashInferStats();
    private static native long[] nativeFlashInferStats();
}
