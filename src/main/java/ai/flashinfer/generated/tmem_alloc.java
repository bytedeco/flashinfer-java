package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:305 (function). */
public final class tmem_alloc implements ai.flashinfer.NativeMappable {
    private final long address;
    public tmem_alloc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:305 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_tmem_alloc();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:106 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tmem_alloc();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:138 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tmem_alloc();
    /** colonels/fused_moe_helpers.cuh:1292 */
    public static native void colonels_fused_moe_helpers_tmem_alloc();
}
