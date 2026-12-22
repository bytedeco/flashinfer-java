package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:311 (function). */
public final class tmem_relinquish implements ai.flashinfer.NativeMappable {
    private final long address;
    public tmem_relinquish(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:311 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_tmem_relinquish();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:112 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_tmem_relinquish();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:144 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_tmem_relinquish();
}
