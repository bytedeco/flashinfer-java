package ai.flashinfer.generated;

/** Generated from gemm/bf16_gemm_cutlass_template.h:46 (function). */
public final class genericBf16GemmKernelLauncherSm100 implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericBf16GemmKernelLauncherSm100(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bf16_gemm_cutlass_template.h:46 */
    public static native void gemm_bf16_gemm_cutlass_template_genericBf16GemmKernelLauncherSm100();
    /** gemm/bf16_gemm_template_sm100.h:65 */
    public static native void gemm_bf16_gemm_template_sm100_genericBf16GemmKernelLauncherSm100();
}
