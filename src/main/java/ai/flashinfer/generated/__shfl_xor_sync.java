package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:70 (function). */
public final class __shfl_xor_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public __shfl_xor_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:70 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup___shfl_xor_sync();
    /** math.cuh:236 */
    public static native void math___shfl_xor_sync();
    /** norm/ln_silu_headers.cuh:425 */
    public static native void norm_ln_silu_headers___shfl_xor_sync();
}
