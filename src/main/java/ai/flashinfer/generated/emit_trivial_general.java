package ai.flashinfer.generated;

/** Generated from attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1327 (function). */
public final class emit_trivial_general implements ai.flashinfer.NativeMappable {
    private final long address;
    public emit_trivial_general(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1327 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_emit_trivial_general();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:1368 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_emit_trivial_general();
}
