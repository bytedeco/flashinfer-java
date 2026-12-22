package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:193 (function). */
public final class GetGraphEdgeCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetGraphEdgeCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:193 */
    public static native void fused_moe_da_moe_GetGraphEdgeCount();
}
