package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:325 (function). */
public final class DMA_B_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public DMA_B_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:325 */
    public static native void gemm_tgv_gemm_DMA_B_warp();
}
