package ai.flashinfer.generated;

/** Generated from trtllm/batched_gemm/KernelRunner.h:219 (function). */
public final class selectGemmConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectGemmConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/batched_gemm/KernelRunner.h:219 */
    public static native void trtllm_batched_gemm_KernelRunner_selectGemmConfig();
}
