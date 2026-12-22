package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/common/params.h:24 (class). */
public final class Qkv_params implements ai.flashinfer.NativeMappable {
    private final long address;
    public Qkv_params(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long q_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long k_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long v_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long q_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long k_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long v_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long q_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long k_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long v_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long ds_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long ds_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long ds_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfq_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfk_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfv_batch_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfq_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfk_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfv_row_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfq_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfk_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long sfv_head_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/params.h. */
    public native long h_h_k_ratio();
}
