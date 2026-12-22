package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1456 (function). */
public final class selectKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1456 */
    public static native void trtllm_fmha_fmhaKernels_selectKernel();
}
