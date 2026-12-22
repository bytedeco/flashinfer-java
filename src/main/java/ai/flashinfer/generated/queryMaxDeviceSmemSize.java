package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:184 (function). */
public final class queryMaxDeviceSmemSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public queryMaxDeviceSmemSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:184 */
    public static native void trtllm_fmha_fmhaKernels_queryMaxDeviceSmemSize();
}
