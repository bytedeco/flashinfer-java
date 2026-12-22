package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:54 (function). */
public final class prefetch_l2_bulk implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_l2_bulk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:54 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_prefetch_l2_bulk();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:75 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_prefetch_l2_bulk();
}
