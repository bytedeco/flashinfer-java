package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1879 (function). */
public final class mark_candidates_pad implements ai.flashinfer.NativeMappable {
    private final long address;
    public mark_candidates_pad(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1879 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_mark_candidates_pad();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1926 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_mark_candidates_pad();
}
