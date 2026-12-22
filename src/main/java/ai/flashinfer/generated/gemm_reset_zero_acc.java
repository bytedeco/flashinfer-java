package ai.flashinfer.generated;

/** Generated from attention/blackwell/collective/fmha_common.hpp:66 (function). */
public final class gemm_reset_zero_acc implements ai.flashinfer.NativeMappable {
    private final long address;
    public gemm_reset_zero_acc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/collective/fmha_common.hpp:66 */
    public static native void attention_blackwell_collective_fmha_common_gemm_reset_zero_acc();
}
