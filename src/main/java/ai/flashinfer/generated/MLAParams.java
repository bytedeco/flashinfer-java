package ai.flashinfer.generated;

/** Generated from attention/mla_params.cuh:24 (class). */
public final class MLAParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public MLAParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_params.cuh. */
    public native long block_size();
    /** Mapped field from attention/mla_params.cuh. */
    public native long num_heads();
    /** Mapped field from attention/mla_params.cuh. */
    public native long q_nope_stride_n();
    /** Mapped field from attention/mla_params.cuh. */
    public native long q_nope_stride_h();
    /** Mapped field from attention/mla_params.cuh. */
    public native long q_pe_stride_n();
    /** Mapped field from attention/mla_params.cuh. */
    public native long q_pe_stride_h();
    /** Mapped field from attention/mla_params.cuh. */
    public native long ckv_stride_page();
    /** Mapped field from attention/mla_params.cuh. */
    public native long ckv_stride_n();
    /** Mapped field from attention/mla_params.cuh. */
    public native long kpe_stride_page();
    /** Mapped field from attention/mla_params.cuh. */
    public native long kpe_stride_n();
    /** Mapped field from attention/mla_params.cuh. */
    public native long o_stride_n();
    /** Mapped field from attention/mla_params.cuh. */
    public native long o_stride_h();
    /** Mapped field from attention/mla_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/mla_params.cuh. */
    public native long return_lse_base_on_e();
}
