package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:100 (function). */
public final class get_current_pool_block_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_current_pool_block_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:100 */
    public static native void megamoe_scheduler_get_current_pool_block_offset();
}
