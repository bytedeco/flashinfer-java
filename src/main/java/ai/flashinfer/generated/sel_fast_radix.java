package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2575 (function). */
public final class sel_fast_radix implements ai.flashinfer.NativeMappable {
    private final long address;
    public sel_fast_radix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2575 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_sel_fast_radix();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:2620 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_sel_fast_radix();
}
