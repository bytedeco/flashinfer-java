package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm.cuh:599 (function). */
public final class EPILOG_warp implements ai.flashinfer.NativeMappable {
    private final long address;
    public EPILOG_warp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm.cuh:599 */
    public static native void gemm_tgv_gemm_EPILOG_warp();
}
