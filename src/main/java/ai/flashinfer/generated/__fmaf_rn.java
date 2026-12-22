package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/mega.cuh:35 (function). */
public final class __fmaf_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public __fmaf_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/mega.cuh:35 */
    public static native void attention_sparse_mla_sm120_compute_mega___fmaf_rn();
    /** norm/fused_dit_layernorm.cuh:60 */
    public static native void norm_fused_dit_layernorm___fmaf_rn();
}
