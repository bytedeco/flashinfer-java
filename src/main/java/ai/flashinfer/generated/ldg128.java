package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:233 (function). */
public final class ldg128 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg128(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:233 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_ldg128();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:189 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_ldg128();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:189 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_ldg128();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:159 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg128();
}
