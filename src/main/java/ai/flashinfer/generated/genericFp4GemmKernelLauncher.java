package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:51 (function). */
public final class genericFp4GemmKernelLauncher implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericFp4GemmKernelLauncher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:51 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_genericFp4GemmKernelLauncher();
    /** gemm/fp4_gemm_template_sm120.h:77 */
    public static native void gemm_fp4_gemm_template_sm120_genericFp4GemmKernelLauncher();
    /** gemm/fp4_gemm_template_sm100.h:94 */
    public static native void gemm_fp4_gemm_template_sm100_genericFp4GemmKernelLauncher();
}
