package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_fp8_groupwise_sm100.cuh:73 (function). */
public final class CutlassFP8GroupwiseScaledGroupGEMMSM100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassFP8GroupwiseScaledGroupGEMMSM100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:73 */
    public static native void gemm_group_gemm_fp8_groupwise_sm100_CutlassFP8GroupwiseScaledGroupGEMMSM100();
}
