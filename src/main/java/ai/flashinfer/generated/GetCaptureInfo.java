package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:90 (function). */
public final class GetCaptureInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetCaptureInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:90 */
    public static native void fused_moe_da_moe_GetCaptureInfo();
}
