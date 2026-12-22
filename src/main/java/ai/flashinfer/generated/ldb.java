package ai.flashinfer.generated;

/** Generated from gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:29 (function). */
public final class ldb implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:29 */
    public static native void gemm_specialized_gemm_fp8_blockwise_sm120_fx103_ldb();
}
