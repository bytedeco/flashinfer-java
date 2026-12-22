package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/common.cuh:53 (function). */
public final class quantize_e4m3_byte implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_e4m3_byte(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/common.cuh:53 */
    public static native void attention_sparse_mla_sm120_arch_common_quantize_e4m3_byte();
    /** attention/sparse_mla_sm120/arch/common.cuh:68 */
    public static native void attention_sparse_mla_sm120_arch_common_quantize_e4m3_byte_2();
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:106 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_quantize_e4m3_byte();
}
