package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1855 (function). */
public final class rank_candidates implements ai.flashinfer.NativeMappable {
    private final long address;
    public rank_candidates(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1855 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_rank_candidates();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1902 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_rank_candidates();
}
