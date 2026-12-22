package ai.flashinfer.generated;

/** Generated from attention/decode_mla_cute_sm80.cuh:86 (function). */
public final class BatchDecodeWithPagedKVCacheKernelMlaCuteSM80 implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeWithPagedKVCacheKernelMlaCuteSM80(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode_mla_cute_sm80.cuh:86 */
    public static native void attention_decode_mla_cute_sm80_BatchDecodeWithPagedKVCacheKernelMlaCuteSM80();
    /** attention/scheduler.cuh:49 */
    public static native void attention_scheduler_BatchDecodeWithPagedKVCacheKernelMlaCuteSM80();
}
