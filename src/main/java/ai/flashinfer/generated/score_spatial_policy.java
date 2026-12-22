package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:69 (function). */
public final class score_spatial_policy implements ai.flashinfer.NativeMappable {
    private final long address;
    public score_spatial_policy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:69 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_score_spatial_policy();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:90 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_score_spatial_policy();
}
