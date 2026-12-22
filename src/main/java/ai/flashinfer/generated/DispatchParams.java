package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:135 (class). */
public final class DispatchParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public DispatchParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long landing();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ep_size();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ep_rank();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long num_experts();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long experts_per_rank();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long top_k();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long local_num_tokens();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long max_tokens_per_rank();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long has_topk_weights();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long mx_scales();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long payload_row_bytes();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long scale_row_bytes();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long wire_scale_row_bytes();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long payload_vectors();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long wire_scale_vectors();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long blocks_per_token();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long invalid_expert_id();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long active_rank_mask();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long timeout_cycles();
}
