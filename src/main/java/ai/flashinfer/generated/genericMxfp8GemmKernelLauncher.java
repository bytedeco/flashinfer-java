package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_template_sm100.h:72 (function). */
public final class genericMxfp8GemmKernelLauncher implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericMxfp8GemmKernelLauncher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_template_sm100.h:72 */
    public static native void gemm_mxfp8_gemm_template_sm100_genericMxfp8GemmKernelLauncher();
}
