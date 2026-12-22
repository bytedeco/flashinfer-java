package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:465 (class). */
public final class MmaParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public MmaParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tiled_mma();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCrA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCrB();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCtSFB();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tiled_copy_s2t_SFA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long thr_tCsSFA_s2t();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long thr_tCtSFA_s2t();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tiled_copy_s2t_SFB();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long thr_tCsSFB_s2t();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long thr_tCtSFB_s2t();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCrD();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tCrL1();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:483 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_MmaParams();
}
