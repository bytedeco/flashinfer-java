package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:434 (function). */
public final class store4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public store4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:434 */
    public static native void gemm_mm_mxfp8_smallm_sm107_store4();
}
