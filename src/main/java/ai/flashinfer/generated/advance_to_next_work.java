package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:250 (function). */
public final class advance_to_next_work implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_to_next_work(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:250 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_advance_to_next_work();
}
