package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/common.cuh:91 (function). */
public final class warp8_reduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp8_reduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/common.cuh:91 */
    public static native void attention_sparse_mla_sm120_arch_common_warp8_reduce_sum();
}
