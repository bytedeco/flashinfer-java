package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:763 (function). */
public final class BatchDecodeWithPagedKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:763 */
    public static native void attention_decode_BatchDecodeWithPagedKVCacheDispatched();
}
