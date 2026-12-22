package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:60 (function). */
public final class gemm_interleaved implements ai.flashinfer.NativeMappable {
    private final long address;
    public gemm_interleaved(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:60 */
    public static native void attention_sm120_nvfp4_attention_sm120_common_gemm_with_interleave_gemm_interleaved();
}
