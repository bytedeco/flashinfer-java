package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:253 (function). */
public final class fetch_next_work implements ai.flashinfer.NativeMappable {
    private final long address;
    public fetch_next_work(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:253 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_fetch_next_work();
}
