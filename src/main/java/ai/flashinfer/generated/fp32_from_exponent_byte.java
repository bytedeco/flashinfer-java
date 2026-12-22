package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/scale_convert.cuh:66 (function). */
public final class fp32_from_exponent_byte implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32_from_exponent_byte(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:66 */
    public static native void attention_sparse_mla_sm120_model_scale_convert_fp32_from_exponent_byte();
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:60 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_fp32_from_exponent_byte();
}
