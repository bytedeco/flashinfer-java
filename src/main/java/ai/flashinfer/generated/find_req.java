package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:217 (function). */
public final class find_req implements ai.flashinfer.NativeMappable {
    private final long address;
    public find_req(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:217 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_find_req();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:249 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_find_req();
}
