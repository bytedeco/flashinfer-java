package ai.flashinfer.generated;

/** Generated from attention/default_decode_params.cuh:27 (class). */
public final class SingleDecodeParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public SingleDecodeParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long kv_len();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long num_kv_heads();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long q_stride_n();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long q_stride_h();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long kv_stride_n();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long kv_stride_h();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long window_left();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long logits_soft_cap();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long rope_rcp_scale();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long rope_rcp_theta();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long kv_chunk_size();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long kv_len_2();
    /** attention/default_decode_params.cuh:53 */
    public static native void attention_default_decode_params_SingleDecodeParams();
    /** attention/default_decode_params.cuh:74 */
    public static native void attention_default_decode_params_SingleDecodeParams_2();
}
