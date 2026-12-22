package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:559 (function). */
public final class wgmma_cluster_arrive_relaxed implements ai.flashinfer.NativeMappable {
    private final long address;
    public wgmma_cluster_arrive_relaxed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:559 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_wgmma_cluster_arrive_relaxed();
}
