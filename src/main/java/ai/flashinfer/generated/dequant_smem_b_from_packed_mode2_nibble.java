package ai.flashinfer.generated;

/** Generated from megamoe/sm90_mxfp4_mega_moe_fused.cuh:68 (function). */
public final class dequant_smem_b_from_packed_mode2_nibble implements ai.flashinfer.NativeMappable {
    private final long address;
    public dequant_smem_b_from_packed_mode2_nibble(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:68 */
    public static native void megamoe_sm90_mxfp4_mega_moe_fused_dequant_smem_b_from_packed_mode2_nibble();
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:87 */
    public static native void megamoe_sm90_nvfp4_mega_moe_fused_dequant_smem_b_from_packed_mode2_nibble();
}
