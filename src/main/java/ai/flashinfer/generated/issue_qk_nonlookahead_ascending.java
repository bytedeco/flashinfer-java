package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/gemm.cuh:102 (function). */
public final class issue_qk_nonlookahead_ascending implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_qk_nonlookahead_ascending(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/gemm.cuh:102 */
    public static native void attention_mla_swa_sm90_device_gemm_issue_qk_nonlookahead_ascending();
}
