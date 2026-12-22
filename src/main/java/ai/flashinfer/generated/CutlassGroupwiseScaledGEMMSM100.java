package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm100.cuh:31 (function). */
public final class CutlassGroupwiseScaledGEMMSM100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassGroupwiseScaledGEMMSM100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm100.cuh:31 */
    public static native void gemm_gemm_groupwise_sm100_CutlassGroupwiseScaledGEMMSM100();
}
