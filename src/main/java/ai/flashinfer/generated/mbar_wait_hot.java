package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:188 (function). */
public final class mbar_wait_hot implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_wait_hot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:188 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_mbar_wait_hot();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:220 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_mbar_wait_hot();
}
