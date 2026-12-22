package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:221 (function). */
public final class vec_apply_llama_rope_cos_sin_interleave_reuse_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public vec_apply_llama_rope_cos_sin_interleave_reuse_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:221 */
    public static native void pos_enc_vec_apply_llama_rope_cos_sin_interleave_reuse_half();
}
