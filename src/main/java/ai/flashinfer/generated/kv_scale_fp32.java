package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/scale_mma.cuh:56 (function). */
public final class kv_scale_fp32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_scale_fp32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:56 */
    public static native void attention_sparse_mla_sm120_compute_scale_mma_kv_scale_fp32();
}
