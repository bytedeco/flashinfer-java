package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:393 (function). */
public final class MMA_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public MMA_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:393 */
    public static native void gemm_tgv_gemm_MMA_warp();
}
