package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv4_nvfp4/q_stage.cuh:28 (function). */
public final class quantize_q_nvfp4_to_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_q_nvfp4_to_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/q_stage.cuh:28 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_q_stage_quantize_q_nvfp4_to_smem();
}
