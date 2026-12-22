package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:196 (function). */
public final class wgmma_m64n24 implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_m64n24(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:196 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_m64n24();
}
