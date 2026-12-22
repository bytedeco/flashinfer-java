package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1214 (class). */
public final class HolisticPlanInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public HolisticPlanInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/scheduler.cuh. */
    public native long num_blks_x();
    /** Mapped field from attention/scheduler.cuh. */
    public native long num_blks_y();
    /** Mapped field from attention/scheduler.cuh. */
    public native long q_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long partial_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long q_len_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_len_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long q_start_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_start_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_end_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_head_idx_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long work_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long len_kv_chunk_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long partial_o_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long partial_lse_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long merge_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long merge_o_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long num_qo_len_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long vec();
}
