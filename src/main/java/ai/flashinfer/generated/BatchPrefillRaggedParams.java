package ai.flashinfer.generated;

/** Generated from attention/default_prefill_params.cuh:129 (class). */
public final class BatchPrefillRaggedParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillRaggedParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long group_size();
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
    public native long k_sf_stride_page();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_sf_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long k_sf_stride_h();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_sf_stride_page();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_sf_stride_n();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long v_sf_stride_h();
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
    public native long max_total_num_rows();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long padded_batch_size();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long partition_kv();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long token_pos_in_items_len();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long logits_soft_cap_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long sm_scale_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long token_pos_in_items_len_2();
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
    public native long nnz_qo();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long nnz_kv();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_qo_heads_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long num_kv_heads_2();
    /** Mapped field from attention/default_prefill_params.cuh. */
    public native long group_size_2();
    /** attention/default_prefill_params.cuh:185 */
    public static native void attention_default_prefill_params_BatchPrefillRaggedParams();
    /** attention/default_prefill_params.cuh:234 */
    public static native void attention_default_prefill_params_BatchPrefillRaggedParams_2();
}
