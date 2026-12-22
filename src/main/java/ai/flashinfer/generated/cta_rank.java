package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:61 (function). */
public final class cta_rank implements ai.flashinfer.NativeMappable {
    private final long address;
    public cta_rank(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:61 */
    public static native void gemm_mm_mxfp8_smallm_sm107_cta_rank();
}
