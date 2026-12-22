package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/warp_tiles.cuh:110 (function). */
public final class qk_bf16_from_fp8_nope_16x8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public qk_bf16_from_fp8_nope_16x8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:110 */
    public static native void attention_sparse_mla_sm120_compute_warp_tiles_qk_bf16_from_fp8_nope_16x8();
}
