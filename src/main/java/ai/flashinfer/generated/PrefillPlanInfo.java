package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:703 (class). */
public final class PrefillPlanInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillPlanInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/scheduler.cuh. */
    public native long padded_batch_size();
    /** Mapped field from attention/scheduler.cuh. */
    public native long total_num_rows();
    /** Mapped field from attention/scheduler.cuh. */
    public native long total_num_rows_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long cta_tile_q();
    /** Mapped field from attention/scheduler.cuh. */
    public native long request_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long qo_tile_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_tile_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long merge_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long o_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_chunk_size_ptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long v_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long s_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long block_valid_mask_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long enable_cuda_graph();
    /** Mapped field from attention/scheduler.cuh. */
    public native long split_kv();
}
