package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/gemm.cuh:58 (function). */
public final class issue_qk_ready_lookahead_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_qk_ready_lookahead_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/gemm.cuh:58 */
    public static native void attention_mla_swa_sm90_device_gemm_issue_qk_ready_lookahead_single();
}
