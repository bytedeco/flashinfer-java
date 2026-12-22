package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm120.h:2334 (function). */
public final class load_order_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_order_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2334 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_load_order_barrier();
}
