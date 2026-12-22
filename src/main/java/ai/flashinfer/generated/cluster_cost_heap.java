package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1357 (function). */
public final class cluster_cost_heap implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_cost_heap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1357 */
    public static native void attention_scheduler_cluster_cost_heap();
    /** attention/scheduler.cuh:1710 */
    public static native void attention_scheduler_cluster_cost_heap_2();
}
