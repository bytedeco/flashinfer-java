package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/barrier.cuh:73 (function). */
public final class mbarrier_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/barrier.cuh:73 */
    public static native void attention_sparse_mla_sm120_arch_barrier_mbarrier_arrive();
}
