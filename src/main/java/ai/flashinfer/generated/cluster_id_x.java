package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:529 (function). */
public final class cluster_id_x implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_id_x(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:529 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_cluster_id_x();
}
