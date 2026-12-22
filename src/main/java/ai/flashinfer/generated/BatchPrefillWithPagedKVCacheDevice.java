package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:4278 (function). */
public final class BatchPrefillWithPagedKVCacheDevice implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillWithPagedKVCacheDevice(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:4278 */
    public static native void attention_prefill_BatchPrefillWithPagedKVCacheDevice();
}
