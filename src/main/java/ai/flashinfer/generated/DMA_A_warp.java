package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:199 (function). */
public final class DMA_A_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public DMA_A_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:199 */
    public static native void gemm_tgv_gemm_DMA_A_warp();
}
