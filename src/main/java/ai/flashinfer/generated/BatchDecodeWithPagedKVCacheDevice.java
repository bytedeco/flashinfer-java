package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:406 (function). */
public final class BatchDecodeWithPagedKVCacheDevice implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheDevice(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:406 */
    public static native void attention_decode_BatchDecodeWithPagedKVCacheDevice();
}
