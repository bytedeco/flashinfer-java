package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:574 (function). */
public final class mbar_init_publish implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_init_publish(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:574 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mbar_init_publish();
}
