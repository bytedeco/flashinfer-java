package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:96 (function). */
public final class mbar_wait_local implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_wait_local(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:96 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_mbar_wait_local();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:90 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_mbar_wait_local();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:94 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_mbar_wait_local();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:94 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_mbar_wait_local();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:94 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_mbar_wait_local();
}
