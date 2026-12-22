package ai.flashinfer.generated;

/** Generated from gemm/mm_bf16_cublaslt.cuh:119 (function). */
public final class run_with_descriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public run_with_descriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/mm_bf16_cublaslt.cuh:119 */
    public static native void gemm_mm_bf16_cublaslt_run_with_descriptor();
}
