package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:201 (class). */
public final class StaticPersistentTileSchedulerOld implements ai.flashinfer.NativeMappable {
    private final long address;
    public StaticPersistentTileSchedulerOld(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h. */
    public native long current_work_linear_idx_();
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:223 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_StaticPersistentTileSchedulerOld();
}
