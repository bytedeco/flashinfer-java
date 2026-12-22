package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/mma_sm120.cuh:49 (function). */
public final class mma_fp8_m16n8k32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_fp8_m16n8k32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:49 */
    public static native void attention_sparse_mla_sm120_arch_mma_sm120_mma_fp8_m16n8k32();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:33 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_mma_fp8_m16n8k32();
}
