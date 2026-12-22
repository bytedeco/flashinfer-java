package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:405 (function). */
public final class get_load_pipe_increment implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_load_pipe_increment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:405 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_get_load_pipe_increment();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:414 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_get_load_pipe_increment_2();
}
