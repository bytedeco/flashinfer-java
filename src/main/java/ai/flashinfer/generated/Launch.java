package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:127 (function). */
public final class Launch implements ai.flashinfer.NativeMappable {
    private final long address;
    public Launch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:127 */
    public static native void fused_moe_da_moe_Launch();
}
