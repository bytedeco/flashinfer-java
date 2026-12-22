package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:80 (function). */
public final class smaddr implements ai.flashinfer.NativeMappable {
    private final long address;
    public smaddr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:80 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_smaddr();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:79 */
    public static native void gemm_mm_mxfp8_smallm_sm107_smaddr();
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:406 */
    public static native void fused_moe_fused_moe_w4a16_mxfp4_latent_sm90_kernels_smaddr();
}
