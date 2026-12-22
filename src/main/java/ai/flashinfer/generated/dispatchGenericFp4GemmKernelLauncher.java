package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:80 (function). */
public final class dispatchGenericFp4GemmKernelLauncher implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchGenericFp4GemmKernelLauncher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:80 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_dispatchGenericFp4GemmKernelLauncher();
}
