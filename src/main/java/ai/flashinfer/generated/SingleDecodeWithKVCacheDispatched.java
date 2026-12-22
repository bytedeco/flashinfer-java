package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:674 (function). */
public final class SingleDecodeWithKVCacheDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public SingleDecodeWithKVCacheDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:674 */
    public static native void attention_decode_SingleDecodeWithKVCacheDispatched();
}
