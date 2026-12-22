package ai.flashinfer.generated;

/** Generated from gemm/mm_mxfp8_smallm_sm107.cuh:319 (function). */
public final class add_f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_mxfp8_smallm_sm107.cuh:319 */
    public static native void gemm_mm_mxfp8_smallm_sm107_add_f32();
}
