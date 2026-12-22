package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:1852 (function). */
public final class mma_tail implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_tail(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1852 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_mma_tail();
}
