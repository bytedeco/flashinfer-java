package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:200 (function). */
public final class loadKernels implements ai.flashinfer.NativeMappable {
    private final long address;
    public loadKernels(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:200 */
    public static native void trtllm_fmha_fmhaKernels_loadKernels();
}
