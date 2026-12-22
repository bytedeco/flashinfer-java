package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:216 (function). */
public final class wgmma_ss_m64n16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_ss_m64n16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:216 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_ss_m64n16();
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:58 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_wgmma_ss_m64n16();
}
