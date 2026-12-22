package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:319 (function). */
public final class AddDASwitchToCapture implements ai.flashinfer.NativeMappable {
    private final long address;
    public AddDASwitchToCapture(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:319 */
    public static native void fused_moe_da_moe_AddDASwitchToCapture();
}
