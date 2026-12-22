package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:174 (class). */
public final class CombineParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public CombineParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long landing();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ep_size();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ep_rank();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long top_k();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long local_num_tokens();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long max_tokens_per_rank();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long hidden_size();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long row_vectors();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long blocks_per_token();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long active_rank_mask();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long timeout_cycles();
}
