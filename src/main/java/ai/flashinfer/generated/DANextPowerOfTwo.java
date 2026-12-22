package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:430 (function). */
public final class DANextPowerOfTwo implements ai.flashinfer.NativeMappable {
    private final long address;
    public DANextPowerOfTwo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:430 */
    public static native void fused_moe_da_moe_DANextPowerOfTwo();
}
