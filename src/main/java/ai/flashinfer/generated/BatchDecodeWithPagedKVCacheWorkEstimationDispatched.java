package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:148 (function). */
public final class BatchDecodeWithPagedKVCacheWorkEstimationDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheWorkEstimationDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:148 */
    public static native void attention_scheduler_BatchDecodeWithPagedKVCacheWorkEstimationDispatched();
}
