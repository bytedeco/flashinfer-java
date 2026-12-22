package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_sm100.cuh:354 (function). */
public final class quantizeSmoothed16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantizeSmoothed16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:354 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_quantizeSmoothed16();
}
