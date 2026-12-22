package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:429 (function). */
public final class multiWaveKvSplitMode implements ai.flashinfer.NativeMappable {
    private final long address;
    public multiWaveKvSplitMode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:429 */
    public static native void trtllm_fmha_fmhaKernels_multiWaveKvSplitMode();
}
