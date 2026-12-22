package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/prefill_sm90.cuh:433 (function). */
public final class BatchFP8PrefillWithPagedKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchFP8PrefillWithPagedKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/quantization/prefill_sm90.cuh:433 */
    public static native void attention_hopper_quantization_prefill_sm90_BatchFP8PrefillWithPagedKVCacheDispatched();
}
