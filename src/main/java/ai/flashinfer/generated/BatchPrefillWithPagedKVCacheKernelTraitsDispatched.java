package ai.flashinfer.generated;

/** Generated from attention/hopper/prefill_sm90.cuh:353 (function). */
public final class BatchPrefillWithPagedKVCacheKernelTraitsDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillWithPagedKVCacheKernelTraitsDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/prefill_sm90.cuh:353 */
    public static native void attention_hopper_prefill_sm90_BatchPrefillWithPagedKVCacheKernelTraitsDispatched();
}
