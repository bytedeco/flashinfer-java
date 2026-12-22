package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:115 (class). */
public final class AllReduceParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long elts_total();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long elts_per_rank();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long elts_per_block();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long rank_offset();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long ranks_per_node();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long local_rank();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long barrier_flag();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long fusion_params();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long flag_offset();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long params();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long params_2();
}
