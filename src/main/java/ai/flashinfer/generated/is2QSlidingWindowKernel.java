package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:356 (function). */
public final class is2QSlidingWindowKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public is2QSlidingWindowKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:356 */
    public static native void trtllm_fmha_fmhaKernels_is2QSlidingWindowKernel();
}
