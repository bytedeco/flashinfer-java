package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:589 (function). */
public final class mbar_arrive_expect implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_arrive_expect(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:589 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mbar_arrive_expect();
}
