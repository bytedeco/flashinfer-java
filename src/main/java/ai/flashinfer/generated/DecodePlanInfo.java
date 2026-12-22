package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:377 (class). */
public final class DecodePlanInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public DecodePlanInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/scheduler.cuh. */
    public native long padded_batch_size();
    /** Mapped field from attention/scheduler.cuh. */
    public native long v_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long s_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long request_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_tile_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long o_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long block_valid_mask_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_chunk_size_ptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long enable_cuda_graph();
    /** Mapped field from attention/scheduler.cuh. */
    public native long split_kv();
}
