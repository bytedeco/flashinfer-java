package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm120.cuh:53 (function). */
public final class HandleTrivialGroupwiseGemmDims implements ai.flashinfer.NativeMappable {
    private final long address;
    public HandleTrivialGroupwiseGemmDims(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm120.cuh:53 */
    public static native void gemm_gemm_groupwise_sm120_HandleTrivialGroupwiseGemmDims();
}
