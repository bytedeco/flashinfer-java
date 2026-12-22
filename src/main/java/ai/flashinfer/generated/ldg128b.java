package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:170 (function). */
public final class ldg128b implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg128b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:170 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg128b();
}
