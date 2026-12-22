package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:142 (function). */
public final class tma_load_v_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public tma_load_v_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:142 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_tma_load_v_half();
}
