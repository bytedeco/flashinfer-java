package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:42 (function). */
public final class requantize_e2m1_e4m3_g16_to_e4m3_ue8m0_g32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public requantize_e2m1_e4m3_g16_to_e4m3_ue8m0_g32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:42 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_convert_requantize_e2m1_e4m3_g16_to_e4m3_ue8m0_g32();
}
