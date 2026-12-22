package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1014 (class). */
public final class PrefillPlanSM90Info implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillPlanSM90Info(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/scheduler.cuh. */
    public native long qo_tile_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long qo_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long qo_len_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long kv_len_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long head_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long work_indptr_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long batch_indices_offset();
    /** Mapped field from attention/scheduler.cuh. */
    public native long same_schedule_for_all_heads();
}
