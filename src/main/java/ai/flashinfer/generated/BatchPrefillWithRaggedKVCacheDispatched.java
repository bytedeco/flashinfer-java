package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:4964 (function). */
public final class BatchPrefillWithRaggedKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillWithRaggedKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:4964 */
    public static native void attention_prefill_BatchPrefillWithRaggedKVCacheDispatched();
    /** attention/hopper/prefill_sm90.cuh:546 */
    public static native void attention_hopper_prefill_sm90_BatchPrefillWithRaggedKVCacheDispatched();
}
