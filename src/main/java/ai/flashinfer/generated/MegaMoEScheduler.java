package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:13 (class). */
public final class MegaMoEScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public MegaMoEScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:58 */
    public static native void megamoe_scheduler_MegaMoEScheduler();
}
