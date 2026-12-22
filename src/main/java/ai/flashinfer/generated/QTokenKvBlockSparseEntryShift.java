package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:939 (function). */
public final class QTokenKvBlockSparseEntryShift implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseEntryShift(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:939 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_QTokenKvBlockSparseEntryShift();
}
