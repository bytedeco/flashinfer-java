package ai.flashinfer.generated;

/** Generated from megamoe/scheduler.cuh:325 (class). */
public final class InterleavedMegaMoEScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public InterleavedMegaMoEScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/scheduler.cuh:356 */
    public static native void megamoe_scheduler_InterleavedMegaMoEScheduler();
}
