package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2209 (function). */
public final class collective_epilogue implements ai.flashinfer.NativeMappable {
    private final long address;
    public collective_epilogue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2209 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_collective_epilogue();
}
