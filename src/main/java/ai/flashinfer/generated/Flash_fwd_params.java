package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/common/params.h:64 (class). */
public final class Flash_fwd_params implements ai.flashinfer.NativeMappable {
    private final long address;
    public Flash_fwd_params(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long o_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long o_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long o_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long total_blocks();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long seqlen_s();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long scale_softmax();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long scale_softmax_log2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long scale_softmax_log2_half2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long knew_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long vnew_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long knew_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long vnew_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long knew_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long vnew_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long block_table_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long page_block_size();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long p_dropout();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long p_dropout_in_uint8_t();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long rp_dropout();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long scale_softmax_rp_dropout();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long is_bf16();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long is_e4m3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long is_causal();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long per_block_mean();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long is_seqlens_k_cumulative();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long is_rotary_interleaved();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long num_splits();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long alibi_slopes_batch_stride();
}
