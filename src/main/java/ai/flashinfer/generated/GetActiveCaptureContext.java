package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:298 (function). */
public final class GetActiveCaptureContext implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetActiveCaptureContext(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:298 */
    public static native void fused_moe_da_moe_GetActiveCaptureContext();
}
