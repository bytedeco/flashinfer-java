package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:340 (function). */
public final class term_rebalanced implements ai.flashinfer.NativeMappable {
    private final long address;
    public term_rebalanced(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:340 */
    public static native void gemm_mm_mxfp8_smallm_sm107_term_rebalanced();
}
