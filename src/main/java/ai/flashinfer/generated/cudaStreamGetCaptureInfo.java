package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:94 (function). */
public final class cudaStreamGetCaptureInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaStreamGetCaptureInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:94 */
    public static native void fused_moe_da_moe_cudaStreamGetCaptureInfo();
}
