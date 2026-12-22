package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:81 (function). */
public final class cluster_wait_acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_wait_acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:81 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cluster_wait_acquire();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:73 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_cluster_wait_acquire();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:83 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_cluster_wait_acquire();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:77 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cluster_wait_acquire();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:77 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cluster_wait_acquire();
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:36 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_hmma_cluster_wait_acquire();
}
