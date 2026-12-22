package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:655 (function). */
public final class DAFinishSelection implements ai.flashinfer.NativeMappable {
    private final long address;
    public DAFinishSelection(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:655 */
    public static native void fused_moe_da_moe_DAFinishSelection();
}
