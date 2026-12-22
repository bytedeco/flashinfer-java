package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:103 (function). */
public final class AddGraphNode implements ai.flashinfer.NativeMappable {
    private final long address;
    public AddGraphNode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:103 */
    public static native void fused_moe_da_moe_AddGraphNode();
}
