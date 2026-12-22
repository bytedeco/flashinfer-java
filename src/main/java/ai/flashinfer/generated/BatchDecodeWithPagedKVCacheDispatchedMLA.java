package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:1133 (function). */
public final class BatchDecodeWithPagedKVCacheDispatchedMLA implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheDispatchedMLA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:1133 */
    public static native void attention_decode_BatchDecodeWithPagedKVCacheDispatchedMLA();
}
