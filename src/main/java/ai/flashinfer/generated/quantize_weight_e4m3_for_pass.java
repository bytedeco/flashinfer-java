package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/scale_mma.cuh:100 (function). */
public final class quantize_weight_e4m3_for_pass implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_weight_e4m3_for_pass(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:100 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_quantize_weight_e4m3_for_pass();
}
