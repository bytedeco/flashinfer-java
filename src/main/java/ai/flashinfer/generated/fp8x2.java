package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:181 (function). */
public final class fp8x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:181 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_fp8x2();
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:27 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_fp8x2();
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:29 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_mwg_fp8x2();
}
