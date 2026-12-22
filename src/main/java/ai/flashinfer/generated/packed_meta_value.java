package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1320 (function). */
public final class packed_meta_value implements ai.flashinfer.NativeMappable {
    private final long address;
    public packed_meta_value(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1320 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_packed_meta_value();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1361 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_packed_meta_value();
}
