package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:79 (function). */
public final class get_pool_block_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_pool_block_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:79 */
    public static native void megamoe_scheduler_get_pool_block_offset();
    /** megamoe/scheduler.cuh:379 */
    public static native void megamoe_scheduler_get_pool_block_offset_2();
}
