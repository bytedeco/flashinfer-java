package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:26 (function). */
public final class gpuAssert implements ai.flashinfer.NativeMappable {
    private final long address;
    public gpuAssert(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:26 */
    public static native void colonels_fused_moe_helpers_gpuAssert();
}
