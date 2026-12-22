package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:211 (function). */
public final class tm_fence_before_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public tm_fence_before_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:211 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tm_fence_before_sync();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:243 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tm_fence_before_sync();
}
