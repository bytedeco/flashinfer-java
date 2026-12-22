package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:36 (function). */
public final class sm_addr implements ai.flashinfer.NativeMappable {
    private final long address;
    public sm_addr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:36 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_sm_addr();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:57 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_sm_addr();
}
