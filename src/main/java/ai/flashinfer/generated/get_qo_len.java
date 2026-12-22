package ai.flashinfer.generated;

/** Generated from attention/default_decode_params.cuh:100 (function). */
public final class get_qo_len implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_qo_len(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/default_decode_params.cuh:100 */
    public static native void attention_default_decode_params_get_qo_len();
    /** attention/default_decode_params.cuh:188 */
    public static native void attention_default_decode_params_get_qo_len_2();
    /** attention/default_decode_params.cuh:270 */
    public static native void attention_default_decode_params_get_qo_len_3();
    /** attention/default_prefill_params.cuh:120 */
    public static native void attention_default_prefill_params_get_qo_len();
    /** attention/default_prefill_params.cuh:291 */
    public static native void attention_default_prefill_params_get_qo_len_2();
    /** attention/default_prefill_params.cuh:436 */
    public static native void attention_default_prefill_params_get_qo_len_3();
}
