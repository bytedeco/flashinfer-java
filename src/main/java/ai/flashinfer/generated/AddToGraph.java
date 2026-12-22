package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:135 (function). */
public final class AddToGraph implements ai.flashinfer.NativeMappable {
    private final long address;
    public AddToGraph(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:135 */
    public static native void fused_moe_da_moe_AddToGraph();
}
