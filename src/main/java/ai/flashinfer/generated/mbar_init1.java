package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:120 (function). */
public final class mbar_init1 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_init1(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:120 */
    public static native void gemm_mm_mxfp8_smallm_sm107_mbar_init1();
}
