package ai.flashinfer.generated;

/** Generated from megamoe/barrier.cuh:35 (function). */
public final class nvlink_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public nvlink_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/barrier.cuh:35 */
    public static native void megamoe_barrier_nvlink_barrier();
}
