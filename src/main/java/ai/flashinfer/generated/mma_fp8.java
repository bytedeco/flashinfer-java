package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:144 (function). */
public final class mma_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:144 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_mma_fp8();
    /** attention/hopper/quantization/mainloop_mma.cuh:16 */
    public static native void attention_hopper_quantization_mainloop_mma_mma_fp8();
}
