package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2518 (function). */
public final class local_collective_epilogue implements ai.flashinfer.NativeMappable {
    private final long address;
    public local_collective_epilogue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2518 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_local_collective_epilogue();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2552 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_local_collective_epilogue_2();
}
