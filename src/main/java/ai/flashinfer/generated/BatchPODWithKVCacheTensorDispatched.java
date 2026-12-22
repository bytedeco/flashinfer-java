package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:160 (function). */
public final class BatchPODWithKVCacheTensorDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPODWithKVCacheTensorDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:160 */
    public static native void attention_batch_pod_BatchPODWithKVCacheTensorDispatched();
}
