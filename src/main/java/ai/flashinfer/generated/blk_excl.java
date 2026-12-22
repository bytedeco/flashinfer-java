package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1629 (function). */
public final class blk_excl implements ai.flashinfer.NativeMappable {
    private final long address;
    public blk_excl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1629 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_blk_excl();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1676 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_blk_excl();
}
