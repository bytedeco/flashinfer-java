package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/barrier.cuh:38 (function). */
public final class bar_sync_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public bar_sync_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/barrier.cuh:38 */
    public static native void attention_sparse_mla_sm120_arch_barrier_bar_sync_t();
}
