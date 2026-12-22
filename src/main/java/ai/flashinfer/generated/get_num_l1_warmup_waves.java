package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:268 (function). */
public final class get_num_l1_warmup_waves implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_l1_warmup_waves(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:268 */
    public static native void megamoe_scheduler_get_num_l1_warmup_waves();
}
