package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:591 (function). */
public final class make_tiled_copy_D implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_tiled_copy_D(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:591 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_make_tiled_copy_D();
}
