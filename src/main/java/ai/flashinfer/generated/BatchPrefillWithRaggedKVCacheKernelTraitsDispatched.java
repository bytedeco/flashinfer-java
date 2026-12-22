package ai.flashinfer.generated;

/** Generated from attention/hopper/prefill_sm90.cuh:430 (function). */
public final class BatchPrefillWithRaggedKVCacheKernelTraitsDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillWithRaggedKVCacheKernelTraitsDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/prefill_sm90.cuh:430 */
    public static native void attention_hopper_prefill_sm90_BatchPrefillWithRaggedKVCacheKernelTraitsDispatched();
}
