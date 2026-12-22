package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:74 (function). */
public final class cpwait implements ai.flashinfer.NativeMappable {
    private final long address;
    public cpwait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:74 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cpwait();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:66 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_cpwait();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:76 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_cpwait();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:70 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cpwait();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:70 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cpwait();
}
