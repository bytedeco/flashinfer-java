package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/gemm.cuh:2 (function). */
public final class issue_qk_tile_ops implements ai.flashinfer.NativeMappable {
    private final long address;
    public issue_qk_tile_ops(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/gemm.cuh:2 */
    public static native void attention_mla_swa_sm90_device_gemm_issue_qk_tile_ops();
}
