package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:64 (function). */
public final class blo implements ai.flashinfer.NativeMappable {
    private final long address;
    public blo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:64 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_hmma_blo();
}
