package ai.flashinfer.generated;

/** Generated from attention/default_decode_params.cuh:102 (function). */
public final class get_kv_len implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_kv_len(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/default_decode_params.cuh:102 */
    public static native void attention_default_decode_params_get_kv_len();
    /** attention/default_decode_params.cuh:190 */
    public static native void attention_default_decode_params_get_kv_len_2();
    /** attention/default_decode_params.cuh:272 */
    public static native void attention_default_decode_params_get_kv_len_3();
    /** attention/default_prefill_params.cuh:124 */
    public static native void attention_default_prefill_params_get_kv_len();
    /** attention/default_prefill_params.cuh:295 */
    public static native void attention_default_prefill_params_get_kv_len_2();
    /** attention/default_prefill_params.cuh:440 */
    public static native void attention_default_prefill_params_get_kv_len_3();
}
