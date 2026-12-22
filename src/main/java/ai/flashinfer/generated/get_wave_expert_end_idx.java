package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:63 (function). */
public final class get_wave_expert_end_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_wave_expert_end_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:63 */
    public static native void megamoe_scheduler_get_wave_expert_end_idx();
}
