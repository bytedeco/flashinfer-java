package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:172 (function). */
public final class umma_commit implements ai.flashinfer.NativeMappable {
    private final long address;
    public umma_commit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:172 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_umma_commit();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:204 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_umma_commit();
}
