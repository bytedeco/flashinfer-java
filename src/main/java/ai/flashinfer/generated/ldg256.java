package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:240 (function). */
public final class ldg256 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg256(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:240 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_ldg256();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:196 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_ldg256();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:196 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_ldg256();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:189 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg256();
}
