package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:236 (function). */
public final class getNumLoadedKernels implements ai.flashinfer.NativeMappable {
    private final long address;
    public getNumLoadedKernels(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:236 */
    public static native void trtllm_fmha_fmhaKernels_getNumLoadedKernels();
}
