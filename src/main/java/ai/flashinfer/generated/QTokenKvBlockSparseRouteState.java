package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:181 (class). */
public final class QTokenKvBlockSparseRouteState implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseRouteState(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long valid();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long request();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long first_row();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long query_count();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long first_position();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long last_position();
}
