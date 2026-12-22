package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_fp8_groupwise_sm120.cuh:84 (function). */
public final class CutlassFP8GroupwiseScaledGroupGEMMSM120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassFP8GroupwiseScaledGroupGEMMSM120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:84 */
    public static native void gemm_group_gemm_fp8_groupwise_sm120_CutlassFP8GroupwiseScaledGroupGEMMSM120();
}
