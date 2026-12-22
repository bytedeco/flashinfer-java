package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:406 (class). */
public final class LoadParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public LoadParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long k_tiles();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tAgA_mkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tBgB_nkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tAsA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tBsB();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tAgSFA_mkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tBgSFB_nkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tAsSFA();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tBsSFB();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_a();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_b();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_sfa();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_sfb();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tDgD_mkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tDsD();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tL1gL1_nkl();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long tL1sL1();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_d();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm100.h. */
    public native long mcast_mask_l1();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:436 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_LoadParams();
}
