package ai.flashinfer.generated;

/** Generated from attention/hopper/prefill_sm90.cuh:291 (function). */
public final class SinglePrefillWithKVCacheKernelTraitsDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public SinglePrefillWithKVCacheKernelTraitsDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/prefill_sm90.cuh:291 */
    public static native void attention_hopper_prefill_sm90_SinglePrefillWithKVCacheKernelTraitsDispatched();
}
