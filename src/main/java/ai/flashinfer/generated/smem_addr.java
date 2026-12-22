package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:582 (function). */
public final class smem_addr implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_addr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:582 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_smem_addr();
}
