package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2186 (function). */
public final class msb_set implements ai.flashinfer.NativeMappable {
    private final long address;
    public msb_set(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2186 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_msb_set();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:2231 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_msb_set();
}
