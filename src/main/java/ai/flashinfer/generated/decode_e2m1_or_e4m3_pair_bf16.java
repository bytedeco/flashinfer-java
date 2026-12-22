package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/packed_to_bf16.cuh:8 (function). */
public final class decode_e2m1_or_e4m3_pair_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public decode_e2m1_or_e4m3_pair_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/packed_to_bf16.cuh:8 */
    public static native void attention_sparse_mla_sm120_compute_packed_to_bf16_decode_e2m1_or_e4m3_pair_bf16();
}
