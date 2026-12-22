package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:314 (function). */
public final class tmem_dealloc implements ai.flashinfer.NativeMappable {
    private final long address;
    public tmem_dealloc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:314 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_tmem_dealloc();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:115 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tmem_dealloc();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:147 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tmem_dealloc();
    /** colonels/fused_moe_helpers.cuh:1298 */
    public static native void colonels_fused_moe_helpers_tmem_dealloc();
}
