package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:801 (function). */
public final class init_tmem_tensors implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_tmem_tensors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:801 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_init_tmem_tensors();
}
