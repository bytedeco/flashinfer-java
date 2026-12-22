package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:58 (function). */
public final class sptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public sptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:58 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_sptr();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:58 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_sptr();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:57 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_sptr();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:54 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_sptr();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:54 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_sptr();
}
