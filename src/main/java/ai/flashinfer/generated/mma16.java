package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:142 (function). */
public final class mma16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:142 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_mma16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:179 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_mma16();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:160 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_mma16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:135 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_mma16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:135 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_mma16();
}
