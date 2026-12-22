package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_sm100.cuh:350 (function). */
public final class loadBf16x8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public loadBf16x8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:350 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_loadBf16x8();
}
