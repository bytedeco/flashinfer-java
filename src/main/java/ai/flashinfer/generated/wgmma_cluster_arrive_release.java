package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:567 (function). */
public final class wgmma_cluster_arrive_release implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_cluster_arrive_release(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:567 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_cluster_arrive_release();
}
