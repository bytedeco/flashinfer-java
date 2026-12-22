package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:346 (function). */
public final class scalbnf implements ai.flashinfer.NativeMappable {
    private final long address;
    public scalbnf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:346 */
    public static native void gemm_mm_mxfp8_smallm_sm107_scalbnf();
}
