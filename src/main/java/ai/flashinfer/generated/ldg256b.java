package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:195 (function). */
public final class ldg256b implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg256b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:195 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg256b();
}
