package ai.flashinfer.generated;

/** Generated from attention/default_decode_params.cuh:195 (class). */
public final class BatchDecodeParamsMLA implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchDecodeParamsMLA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long sm_scale();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long paged_kv();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long padded_batch_size();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long window_left();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long logits_soft_cap();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long rope_rcp_scale();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long rope_rcp_theta();
    /** Mapped field from attention/default_decode_params.cuh. */
    public native long partition_kv();
    /** attention/default_decode_params.cuh:224 */
    public static native void attention_default_decode_params_BatchDecodeParamsMLA();
    /** attention/default_decode_params.cuh:245 */
    public static native void attention_default_decode_params_BatchDecodeParamsMLA_2();
}
