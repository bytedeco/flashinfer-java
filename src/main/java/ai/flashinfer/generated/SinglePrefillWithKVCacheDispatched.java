package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:3100 (function). */
public final class SinglePrefillWithKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public SinglePrefillWithKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:3100 */
    public static native void attention_prefill_SinglePrefillWithKVCacheDispatched();
    /** attention/hopper/prefill_sm90.cuh:526 */
    public static native void attention_hopper_prefill_sm90_SinglePrefillWithKVCacheDispatched();
}
