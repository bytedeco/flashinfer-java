package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2634 (function). */
public final class SinglePrefillWithKVCacheDevice implements ai.flashinfer.NativeMappable {
    private final long address;
    public SinglePrefillWithKVCacheDevice(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2634 */
    public static native void attention_prefill_SinglePrefillWithKVCacheDevice();
}
