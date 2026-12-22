package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_cutlass.h:77 (function). */
public final class nvfp4_svdquant_gemm_run implements ai.flashinfer.NativeMappable {
    private final long address;
    public nvfp4_svdquant_gemm_run(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_cutlass.h:77 */
    public static native void gemm_nvfp4_svdquant_gemm_cutlass_nvfp4_svdquant_gemm_run();
}
