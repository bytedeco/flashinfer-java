package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:84 (function). */
public final class add4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public add4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:84 */
    public static native void gemm_mm_mxfp8_smallm_sm107_add4();
}
