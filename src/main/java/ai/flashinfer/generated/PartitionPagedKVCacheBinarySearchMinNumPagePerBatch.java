package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:73 (function). */
public final class PartitionPagedKVCacheBinarySearchMinNumPagePerBatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public PartitionPagedKVCacheBinarySearchMinNumPagePerBatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:73 */
    public static native void attention_scheduler_PartitionPagedKVCacheBinarySearchMinNumPagePerBatch();
}
