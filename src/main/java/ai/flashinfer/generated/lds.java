package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:47 (function). */
public final class lds implements ai.flashinfer.NativeMappable {
    private final long address;
    public lds(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:47 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_fx103_lds();
}
