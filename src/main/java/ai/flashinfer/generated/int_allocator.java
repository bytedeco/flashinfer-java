package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1156 (function). */
public final class int_allocator implements ai.flashinfer.NativeMappable {
    private final long address;
    public int_allocator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1156 */
    public static native void attention_scheduler_int_allocator();
    /** attention/scheduler.cuh:1359 */
    public static native void attention_scheduler_int_allocator_2();
    /** attention/scheduler.cuh:1814 */
    public static native void attention_scheduler_int_allocator_3();
}
