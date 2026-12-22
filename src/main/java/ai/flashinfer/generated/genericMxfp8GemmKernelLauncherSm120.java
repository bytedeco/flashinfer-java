package ai.flashinfer.generated;

/** Generated from gemm/mxfp8_gemm_template_sm120.h:46 (function). */
public final class genericMxfp8GemmKernelLauncherSm120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericMxfp8GemmKernelLauncherSm120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mxfp8_gemm_template_sm120.h:46 */
    public static native void gemm_mxfp8_gemm_template_sm120_genericMxfp8GemmKernelLauncherSm120();
}
