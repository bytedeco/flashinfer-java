package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:62 (function). */
public final class cp16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public cp16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:62 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_cp16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:62 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_cp16();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:64 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_cp16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:58 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_cp16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:58 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_cp16();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:40 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_legacy_cp16();
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:61 */
    public static native void attention_fp8_paged_mqa_topk_indexer_sm103_device_cp16();
}
