package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:84 (function). */
public final class cluster_sync_raw implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_sync_raw(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:84 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cluster_sync_raw();
}
