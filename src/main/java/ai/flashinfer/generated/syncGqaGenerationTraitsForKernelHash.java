package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1248 (function). */
public final class syncGqaGenerationTraitsForKernelHash implements ai.flashinfer.NativeMappable {
    private final long address;
    public syncGqaGenerationTraitsForKernelHash(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1248 */
    public static native void trtllm_fmha_fmhaKernels_syncGqaGenerationTraitsForKernelHash();
}
