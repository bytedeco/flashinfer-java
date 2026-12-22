package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm120.cuh:225 (function). */
public final class CutlassGroupwiseScaledGEMMSM120LowLatency implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassGroupwiseScaledGEMMSM120LowLatency(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm120.cuh:225 */
    public static native void gemm_gemm_groupwise_sm120_CutlassGroupwiseScaledGEMMSM120LowLatency();
}
