package ai.flashinfer.generated;

/** Generated from attention/default_prefill_params.cuh:27 (class). */
public final class SinglePrefillParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public SinglePrefillParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long group_size();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long qo_len();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long kv_len();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_kv_heads();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long q_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long q_stride_h();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_stride_h();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_stride_h();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long head_dim();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long window_left();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long logits_soft_cap();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long rope_rcp_scale();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long rope_rcp_theta();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long partition_kv();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long qo_len_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long kv_len_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long logits_soft_cap_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long sm_scale_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long q_stride_n_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_stride_n_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_stride_n_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long o_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long q_stride_h_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_stride_h_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_stride_h_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long o_stride_h();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long qo_len_3();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long kv_len_3();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_qo_heads_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_kv_heads_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long group_size_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long window_left_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long causal();
    /** attention/default_prefill_params.cuh:60 */
    public static native void attention_default_prefill_params_SinglePrefillParams();
    /** attention/default_prefill_params.cuh:87 */
    public static native void attention_default_prefill_params_SinglePrefillParams_2();
}
