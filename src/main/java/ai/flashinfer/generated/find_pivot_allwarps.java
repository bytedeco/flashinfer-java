package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1727 (function). */
public final class find_pivot_allwarps implements ai.flashinfer.NativeMappable {
    private final long address;
    public find_pivot_allwarps(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1727 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_find_pivot_allwarps();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1774 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_find_pivot_allwarps();
}
