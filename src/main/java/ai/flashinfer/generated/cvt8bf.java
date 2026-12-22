package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:167 (function). */
public final class cvt8bf implements ai.flashinfer.NativeMappable {
    private final long address;
    public cvt8bf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:167 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cvt8bf();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:211 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_cvt8bf();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:199 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_cvt8bf();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:167 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cvt8bf();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:167 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cvt8bf();
}
