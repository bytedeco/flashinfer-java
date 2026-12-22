package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:208 (function). */
public final class tm_wait_ld implements ai.flashinfer.NativeMappable {
    private final long address;
    public tm_wait_ld(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:208 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tm_wait_ld();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:240 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tm_wait_ld();
}
