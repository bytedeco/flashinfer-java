package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_template_sm120.h:85 (function). */
public final class genericFp4GemmKernelLauncherStreamK implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericFp4GemmKernelLauncherStreamK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_template_sm120.h:85 */
    public static native void gemm_fp4_gemm_template_sm120_genericFp4GemmKernelLauncherStreamK();
}
