package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:276 (function). */
public final class small_scale_word implements ai.flashinfer.NativeMappable {
    private final long address;
    public small_scale_word(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:276 */
    public static native void gemm_mm_mxfp8_smallm_sm107_small_scale_word();
}
