package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:112 (function). */
public final class get_current_pool_token_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_current_pool_token_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:112 */
    public static native void megamoe_scheduler_get_current_pool_token_offset();
    /** megamoe/scheduler.cuh:118 */
    public static native void megamoe_scheduler_get_current_pool_token_offset_2();
}
