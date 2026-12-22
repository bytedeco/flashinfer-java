package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:375 (function). */
public final class precise_chunk implements ai.flashinfer.NativeMappable {
    private final long address;
    public precise_chunk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:375 */
    public static native void gemm_mm_mxfp8_smallm_sm107_precise_chunk();
}
