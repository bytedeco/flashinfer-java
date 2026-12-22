package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:796 (function). */
public final class slice_accumulator implements ai.flashinfer.NativeMappable {
    private final long address;
    public slice_accumulator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:796 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_slice_accumulator();
}
