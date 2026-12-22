package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_template_sm103.h:75 (function). */
public final class genericFp4UltraGemmKernelLauncher implements ai.flashinfer.NativeMappable {
    private final long address;
    public genericFp4UltraGemmKernelLauncher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_template_sm103.h:75 */
    public static native void gemm_fp4_gemm_template_sm103_genericFp4UltraGemmKernelLauncher();
}
