package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:77 (function). */
public final class quantize_fp32_group16_to_nvfp4_regs implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_fp32_group16_to_nvfp4_regs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:77 */
    public static native void attention_sparse_mla_sm120_compute_nvfp4_quantization_quantize_fp32_group16_to_nvfp4_regs();
}
