package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:1179 (class). */
public final class TensorL1 implements ai.flashinfer.NativeMappable {
    private final long address;
    public TensorL1(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long tiled_mma();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long tiled_mma_2();
}
