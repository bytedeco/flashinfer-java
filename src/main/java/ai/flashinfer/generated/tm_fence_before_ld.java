package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:214 (function). */
public final class tm_fence_before_ld implements ai.flashinfer.NativeMappable {
    private final long address;
    public tm_fence_before_ld(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:214 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tm_fence_before_ld();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:246 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tm_fence_before_ld();
}
