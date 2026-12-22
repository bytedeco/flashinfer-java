package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm120.cuh:111 (function). */
public final class CutlassGroupwiseScaledGEMMSM120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassGroupwiseScaledGEMMSM120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm120.cuh:111 */
    public static native void gemm_gemm_groupwise_sm120_CutlassGroupwiseScaledGEMMSM120();
}
