package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:145 (class). */
public final class QTokenKvBlockSparseMembershipSegment implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseMembershipSegment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long logical_block();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long memberships();
}
