package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_smooth_quantize_sm100.cuh:349 (function). */
public final class padUp implements ai.flashinfer.NativeMappable {
    private final long address;
    public padUp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:349 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_padUp();
}
