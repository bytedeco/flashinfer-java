package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:76 (function). */
public final class make_smem_descriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_smem_descriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:76 */
    public static native void colonels_fused_moe_helpers_make_smem_descriptor();
}
