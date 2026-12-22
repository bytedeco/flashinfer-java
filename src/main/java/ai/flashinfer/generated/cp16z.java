package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:69 (function). */
public final class cp16z implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp16z(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:69 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cp16z();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:71 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_cp16z();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:65 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cp16z();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:65 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cp16z();
}
