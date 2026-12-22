package ai.flashinfer.generated;

/** Generated from gemm/fp8_gemm_template_sm100.h:163 (function). */
public final class genericFp8GemmKernelLauncherSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericFp8GemmKernelLauncherSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8_gemm_template_sm100.h:163 */
    public static native void gemm_fp8_gemm_template_sm100_genericFp8GemmKernelLauncherSm100();
    /** gemm/fp8_gemm_cutlass_template.h:50 */
    public static native void gemm_fp8_gemm_cutlass_template_genericFp8GemmKernelLauncherSm100();
}
