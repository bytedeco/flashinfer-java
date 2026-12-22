package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:180 (function). */
public final class ldg128p implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg128p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:180 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg128p();
}
