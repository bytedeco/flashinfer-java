package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:921 (function). */
public final class BatchDecodeWithPagedKVCacheKernelMLA implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheKernelMLA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:921 */
    public static native void attention_decode_BatchDecodeWithPagedKVCacheKernelMLA();
    /** attention/scheduler.cuh:40 */
    public static native void attention_scheduler_BatchDecodeWithPagedKVCacheKernelMLA();
}
