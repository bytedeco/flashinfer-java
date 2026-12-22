package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/accumulator.cuh:13 (function). */
public final class issue_pv_gemm implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_pv_gemm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/accumulator.cuh:13 */
    public static native void attention_mla_swa_sm90_device_accumulator_issue_pv_gemm();
}
