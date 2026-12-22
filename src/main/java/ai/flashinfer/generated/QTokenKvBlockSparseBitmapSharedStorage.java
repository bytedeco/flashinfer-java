package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:894 (class). */
public final class QTokenKvBlockSparseBitmapSharedStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseBitmapSharedStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long route();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long union_pages();
}
