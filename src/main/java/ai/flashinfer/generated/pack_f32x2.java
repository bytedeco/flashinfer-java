package ai.flashinfer.generated;

/** Generated from gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:165 (function). */
public final class pack_f32x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public pack_f32x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:165 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_decodem_pack_f32x2();
}
