package ai.flashinfer.generated;

/** Generated from trtllm/batched_gemm/KernelRunner.h:147 (class). */
public final class TrtllmGenBatchedGemmRunner implements ai.flashinfer.NativeMappable {
    private final long address;
    public TrtllmGenBatchedGemmRunner(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/batched_gemm/KernelRunner.h. */
    public native long mPassingConfigIndices();
    /** Mapped field from trtllm/batched_gemm/KernelRunner.h. */
    public native long mOptions();
    /** trtllm/batched_gemm/KernelRunner.h:150 */
    public static native void trtllm_batched_gemm_KernelRunner_TrtllmGenBatchedGemmRunner();
}
