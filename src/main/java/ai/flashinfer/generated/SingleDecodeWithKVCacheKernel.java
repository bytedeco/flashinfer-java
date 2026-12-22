package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:218 (function). */
public final class SingleDecodeWithKVCacheKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public SingleDecodeWithKVCacheKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:218 */
    public static native void attention_decode_SingleDecodeWithKVCacheKernel();
}
