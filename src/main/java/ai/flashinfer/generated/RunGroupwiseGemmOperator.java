package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm120.cuh:71 (function). */
public final class RunGroupwiseGemmOperator implements ai.flashinfer.NativeMappable {
    private final long address;
    public RunGroupwiseGemmOperator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm120.cuh:71 */
    public static native void gemm_gemm_groupwise_sm120_RunGroupwiseGemmOperator();
}
