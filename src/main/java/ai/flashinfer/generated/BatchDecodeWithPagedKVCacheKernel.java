package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:625 (function). */
public final class BatchDecodeWithPagedKVCacheKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:625 */
    public static native void attention_decode_BatchDecodeWithPagedKVCacheKernel();
    /** attention/scheduler.cuh:35 */
    public static native void attention_scheduler_BatchDecodeWithPagedKVCacheKernel();
}
