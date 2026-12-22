package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:139 (function). */
public final class SelectedBlockBound implements ai.flashinfer.NativeMappable {
    private final long address;
    public SelectedBlockBound(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:139 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_SelectedBlockBound();
}
