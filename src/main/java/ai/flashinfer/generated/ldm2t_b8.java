package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:129 (function). */
public final class ldm2t_b8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldm2t_b8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:129 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_ldm2t_b8();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:173 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_ldm2t_b8();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:138 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_ldm2t_b8();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:129 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_ldm2t_b8();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:129 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_ldm2t_b8();
}
