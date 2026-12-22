package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:413 (function). */
public final class precise_chunk_rb implements ai.flashinfer.NativeMappable {
    private final long address;
    public precise_chunk_rb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:413 */
    public static native void gemm_mm_mxfp8_smallm_sm107_precise_chunk_rb();
}
