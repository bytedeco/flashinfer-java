package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:98 (function). */
public final class quantize_fp32_group16_to_nvfp4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_fp32_group16_to_nvfp4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:98 */
    public static native void attention_sparse_mla_sm120_compute_nvfp4_quantization_quantize_fp32_group16_to_nvfp4();
}
