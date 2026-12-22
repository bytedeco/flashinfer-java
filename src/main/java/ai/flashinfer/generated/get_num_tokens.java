package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:67 (function). */
public final class get_num_tokens implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_tokens(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:67 */
    public static native void megamoe_scheduler_get_num_tokens();
    /** megamoe/scheduler.cuh:369 */
    public static native void megamoe_scheduler_get_num_tokens_2();
}
