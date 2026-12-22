package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:122 (function). */
public final class QueryPosition implements ai.flashinfer.NativeMappable {
    private final long address;
    public QueryPosition(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:122 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_QueryPosition();
}
