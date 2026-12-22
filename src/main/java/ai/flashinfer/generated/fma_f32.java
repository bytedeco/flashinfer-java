package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:314 (function). */
public final class fma_f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fma_f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:314 */
    public static native void gemm_mm_mxfp8_smallm_sm107_fma_f32();
}
