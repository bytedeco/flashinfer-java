package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1912 (function). */
public final class sel_fast implements ai.flashinfer.NativeMappable {
    private final long address;
    public sel_fast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1912 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_sel_fast();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1959 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_sel_fast();
}
