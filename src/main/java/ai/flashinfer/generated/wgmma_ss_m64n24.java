package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:226 (function). */
public final class wgmma_ss_m64n24 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_ss_m64n24(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:226 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_ss_m64n24();
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:68 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_wgmma_ss_m64n24();
}
