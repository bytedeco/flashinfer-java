package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:5205 (function). */
public final class BatchPrefillWithPagedKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillWithPagedKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:5205 */
    public static native void attention_prefill_BatchPrefillWithPagedKVCacheDispatched();
    /** attention/hopper/prefill_sm90.cuh:567 */
    public static native void attention_hopper_prefill_sm90_BatchPrefillWithPagedKVCacheDispatched();
}
