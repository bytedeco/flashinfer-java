package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:79 (function). */
public final class cluster_wait_acquire_merge implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_wait_acquire_merge(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:79 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_cluster_wait_acquire_merge();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:83 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cluster_wait_acquire_merge();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:83 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cluster_wait_acquire_merge();
}
