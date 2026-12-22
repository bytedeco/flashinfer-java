package ai.flashinfer.generated;

/** Generated from attention/state.cuh:53 (function). */
public final class merge implements ai.flashinfer.NativeMappable {
    private final long address;
    public merge(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/state.cuh:53 */
    public static native void attention_state_merge();
    /** attention/state.cuh:71 */
    public static native void attention_state_merge_2();
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:128 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_fp8_splitkv_decode_merge();
}
