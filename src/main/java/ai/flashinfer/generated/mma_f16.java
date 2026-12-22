package ai.flashinfer.generated;

/** Generated from attention/hopper/mainloop_mma.cuh:18 (function). */
public final class mma_f16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_f16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/mainloop_mma.cuh:18 */
    public static native void attention_hopper_mainloop_mma_mma_f16();
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:39 */
    public static native void gemm_fp8bs_gemm_decodem_sm90_hmma_mma_f16();
}
