package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:700 (function). */
public final class hasCgaSmemReductionKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public hasCgaSmemReductionKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:700 */
    public static native void trtllm_fmha_fmhaKernels_hasCgaSmemReductionKernel();
}
