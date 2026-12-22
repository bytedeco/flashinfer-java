package ai.flashinfer.generated;

/** Generated from attention/hopper/named_barrier.cuh:87 (function). */
public final class mma_init implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_init(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/named_barrier.cuh:87 */
    public static native void attention_hopper_named_barrier_mma_init();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:991 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_mma_init();
}
