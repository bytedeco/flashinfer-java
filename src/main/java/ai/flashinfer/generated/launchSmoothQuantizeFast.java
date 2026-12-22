package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_sm100.cuh:516 (function). */
public final class launchSmoothQuantizeFast implements ai.flashinfer.NativeMappable {
    private final long address;
    public launchSmoothQuantizeFast(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:516 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_launchSmoothQuantizeFast();
}
