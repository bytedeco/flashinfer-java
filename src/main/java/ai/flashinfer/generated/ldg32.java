package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:212 (function). */
public final class ldg32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldg32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:212 */
    public static native void gemm_mm_mxfp8_smallm_sm107_ldg32();
}
