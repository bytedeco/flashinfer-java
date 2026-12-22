package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/cp_async.cuh:99 (function). */
public final class prefetch_l2_line implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_l2_line(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:99 */
    public static native void attention_sparse_mla_sm120_arch_cp_async_prefetch_l2_line();
}
