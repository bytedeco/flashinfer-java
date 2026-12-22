package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/barrier.cuh:90 (function). */
public final class mbarrier_wait_parity implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_wait_parity(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/barrier.cuh:90 */
    public static native void attention_sparse_mla_sm120_arch_barrier_mbarrier_wait_parity();
}
