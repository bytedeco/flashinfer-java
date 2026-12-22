package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:1870 (class). */
public final class GemmUniversalLoRaSm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public GemmUniversalLoRaSm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long epilogue();
    /** Mapped field from gemm/nvfp4_svdquant_gemm_collective_sm120.h. */
    public native long mainloop();
}
