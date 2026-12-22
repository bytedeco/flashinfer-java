package ai.flashinfer.generated;

/** Generated from megamoe/barrier.cuh:17 (function). */
public final class grid_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public grid_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/barrier.cuh:17 */
    public static native void megamoe_barrier_grid_sync();
}
