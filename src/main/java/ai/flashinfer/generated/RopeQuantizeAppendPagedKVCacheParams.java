package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:37 (class). */
public final class RopeQuantizeAppendPagedKVCacheParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeQuantizeAppendPagedKVCacheParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from pos_enc.cuh. */
    public native long nnz();
    /** Mapped field from pos_enc.cuh. */
    public native long num_qo_heads();
    /** Mapped field from pos_enc.cuh. */
    public native long num_kv_heads();
    /** Mapped field from pos_enc.cuh. */
    public native long rope_dim();
    /** Mapped field from pos_enc.cuh. */
    public native long no_rope_dim();
    /** Mapped field from pos_enc.cuh. */
    public native long q_rope_in_stride_n();
    /** Mapped field from pos_enc.cuh. */
    public native long q_rope_in_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long q_nope_in_stride_n();
    /** Mapped field from pos_enc.cuh. */
    public native long q_nope_in_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long q_rope_out_stride_n();
    /** Mapped field from pos_enc.cuh. */
    public native long q_rope_out_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long q_nope_out_stride_n();
    /** Mapped field from pos_enc.cuh. */
    public native long q_nope_out_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long k_rope_in_stride();
    /** Mapped field from pos_enc.cuh. */
    public native long k_rope_in_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long k_nope_in_stride();
    /** Mapped field from pos_enc.cuh. */
    public native long k_nope_in_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long v_in_stride();
    /** Mapped field from pos_enc.cuh. */
    public native long v_in_stride_h();
    /** Mapped field from pos_enc.cuh. */
    public native long quant_scale_q();
    /** Mapped field from pos_enc.cuh. */
    public native long quant_scale_kv();
}
