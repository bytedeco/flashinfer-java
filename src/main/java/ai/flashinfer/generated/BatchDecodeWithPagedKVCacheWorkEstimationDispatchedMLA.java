package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:217 (function). */
public final class BatchDecodeWithPagedKVCacheWorkEstimationDispatchedMLA implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheWorkEstimationDispatchedMLA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:217 */
    public static native void attention_scheduler_BatchDecodeWithPagedKVCacheWorkEstimationDispatchedMLA();
}
