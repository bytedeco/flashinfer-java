package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:55 (function). */
public final class ld_stream_l2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_stream_l2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:55 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_a003_kernel_ld_stream_l2();
}
