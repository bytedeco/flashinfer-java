package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:212 (function). */
public final class GetGraphNodeDependencies implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetGraphNodeDependencies(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:212 */
    public static native void fused_moe_da_moe_GetGraphNodeDependencies();
}
