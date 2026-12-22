package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:411 (function). */
public final class get_store_pipe_increment implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_store_pipe_increment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:411 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_get_store_pipe_increment();
}
