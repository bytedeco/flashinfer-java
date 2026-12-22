package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2122 (function). */
public final class score_bucket implements ai.flashinfer.NativeMappable {
    private final long address;
    public score_bucket(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2122 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_score_bucket();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:2169 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_score_bucket();
}
