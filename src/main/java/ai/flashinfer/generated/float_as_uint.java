package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/model/scale_convert.cuh:43 (function). */
public final class float_as_uint implements ai.flashinfer.NativeMappable {
    private final long address;
    public float_as_uint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:43 */
    public static native void attention_sparse_mla_sm120_model_scale_convert_float_as_uint();
}
