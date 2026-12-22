package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:155 (function). */
public final class operation implements ai.flashinfer.NativeMappable {
    private final long address;
    public operation(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:155 */
    public static native void fused_moe_da_moe_operation();
}
