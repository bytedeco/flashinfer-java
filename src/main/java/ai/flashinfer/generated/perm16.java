package ai.flashinfer.generated;

/** Generated from attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:188 (function). */
public final class perm16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public perm16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:188 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_f16core_perm16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:230 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_perm16();
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:178 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_c12_perm16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short_b8.cuh:186 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_b8_perm16();
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16_short.cuh:186 */
    public static native void attention_msa_sparse_decode_fp8kv_sm103_dkf16_short_perm16();
}
