package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2250 (function). */
public final class scheduler_throttle_pipeline implements ai.flashinfer.NativeMappable {
    private final long address;
    public scheduler_throttle_pipeline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2250 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_scheduler_throttle_pipeline();
}
