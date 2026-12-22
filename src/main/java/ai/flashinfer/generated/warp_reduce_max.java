package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/common.cuh:70 (function). */
public final class warp_reduce_max implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_reduce_max(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/common.cuh:70 */
    public static native void attention_sparse_mla_sm120_arch_common_warp_reduce_max();
    /** norm/ln_silu_headers.cuh:471 */
    public static native void norm_ln_silu_headers_warp_reduce_max();
}
