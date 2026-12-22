package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:116 (function). */
public final class get_current_block_pool_token_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_current_block_pool_token_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:116 */
    public static native void megamoe_scheduler_get_current_block_pool_token_idx();
}
