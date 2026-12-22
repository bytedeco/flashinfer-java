package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:190 (class). */
public final class QTokenKvBlockSparseTouchedMetadataSharedStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseTouchedMetadataSharedStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long temp();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long route();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long union_pages();
}
