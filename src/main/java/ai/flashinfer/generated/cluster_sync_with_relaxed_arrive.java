package ai.flashinfer.generated;

/** Generated from megamoe/barrier.cuh:10 (function). */
public final class cluster_sync_with_relaxed_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_sync_with_relaxed_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/barrier.cuh:10 */
    public static native void megamoe_barrier_cluster_sync_with_relaxed_arrive();
}
