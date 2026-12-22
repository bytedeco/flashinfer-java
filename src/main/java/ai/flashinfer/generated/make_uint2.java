package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:351 (function). */
public final class make_uint2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_uint2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:351 */
    public static native void comm_moe_alltoall_sentinel_make_uint2();
    /** attention/qsa_sparse_paged.cuh:321 */
    public static native void attention_qsa_sparse_paged_make_uint2();
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:38 */
    public static native void megamoe_sm90_nvfp4_mega_moe_mode2_dequant_make_uint2();
    /** megamoe/detail/common.cuh:170 */
    public static native void megamoe_detail_common_make_uint2();
    /** megamoe/detail/fp4_decode.cuh:21 */
    public static native void megamoe_detail_fp4_decode_make_uint2();
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:146 */
    public static native void megamoe_sm90_nvfp4_mega_moe_fused_make_uint2();
    /** megamoe/nvfp4_dequant.cuh:100 */
    public static native void megamoe_nvfp4_dequant_make_uint2();
    /** norm/fused_qk_rmsnorm_rope.cuh:230 */
    public static native void norm_fused_qk_rmsnorm_rope_make_uint2();
}
