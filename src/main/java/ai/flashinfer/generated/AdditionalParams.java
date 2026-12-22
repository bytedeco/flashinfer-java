package ai.flashinfer.generated;

/** Generated from attention/hopper/default_params.cuh:37 (class). */
public final class AdditionalParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public AdditionalParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long logits_soft_cap();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long q_stride_n();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long k_stride_n();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long v_stride_n();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long o_stride_n();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long q_stride_h();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long k_stride_h();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long v_stride_h();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long o_stride_h();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long qo_len();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long kv_len();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long num_kv_heads();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long group_size();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long window_left();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long causal();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long logits_soft_cap_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long sm_scale_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long token_pos_in_items_len();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long q_stride_n_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long k_stride_n_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long v_stride_n_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long o_stride_n_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long q_stride_h_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long k_stride_h_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long v_stride_h_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long o_stride_h_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long nnz_qo();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long nnz_kv();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long num_qo_heads_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long num_kv_heads_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long group_size_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long window_left_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long causal_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long logits_soft_cap_3();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long sm_scale_3();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long token_pos_in_items_len_2();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long q_stride_n_3();
    /** Mapped field from attention/hopper/default_params.cuh. */
    public native long k_stride_n_3();
}
