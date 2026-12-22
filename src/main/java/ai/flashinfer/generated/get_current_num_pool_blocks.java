package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:108 (function). */
public final class get_current_num_pool_blocks implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_current_num_pool_blocks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:108 */
    public static native void megamoe_scheduler_get_current_num_pool_blocks();
}
