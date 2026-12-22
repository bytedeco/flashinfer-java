package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:701 (function). */
public final class DASelectorKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public DASelectorKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:701 */
    public static native void fused_moe_da_moe_DASelectorKernel();
}
