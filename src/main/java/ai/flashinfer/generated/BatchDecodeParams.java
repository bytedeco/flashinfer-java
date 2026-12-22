package ai.flashinfer.generated;

/** Generated from attention/default_decode_params.cuh:107 (class). */
public final class BatchDecodeParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long paged_kv();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long padded_batch_size();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long q_stride_n();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long q_stride_h();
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
    public native long partition_kv();
    /** attention/default_decode_params.cuh:137 */
    public static native void attention_default_decode_params_BatchDecodeParams();
    /** attention/default_decode_params.cuh:160 */
    public static native void attention_default_decode_params_BatchDecodeParams_2();
}
