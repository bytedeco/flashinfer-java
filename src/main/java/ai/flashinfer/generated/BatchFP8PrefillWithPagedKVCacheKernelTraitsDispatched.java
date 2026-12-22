package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/prefill_sm90.cuh:314 (function). */
public final class BatchFP8PrefillWithPagedKVCacheKernelTraitsDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchFP8PrefillWithPagedKVCacheKernelTraitsDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/quantization/prefill_sm90.cuh:314 */
    public static native void attention_hopper_quantization_prefill_sm90_BatchFP8PrefillWithPagedKVCacheKernelTraitsDispatched();
}
