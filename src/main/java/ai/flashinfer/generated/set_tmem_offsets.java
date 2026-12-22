package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:821 (function). */
public final class set_tmem_offsets implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_tmem_offsets(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:821 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_set_tmem_offsets();
}
