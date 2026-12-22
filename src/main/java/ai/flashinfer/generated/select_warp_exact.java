package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1435 (function). */
public final class select_warp_exact implements ai.flashinfer.NativeMappable {
    private final long address;
    public select_warp_exact(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1435 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_select_warp_exact();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1482 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_select_warp_exact();
}
