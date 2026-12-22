package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:177 (function). */
public final class store_tail implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_tail(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:177 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_store_tail();
    /** attention/hopper/quantization/epilogue.cuh:164 */
    public static native void attention_hopper_quantization_epilogue_store_tail();
    /** attention/hopper/epilogue.cuh:205 */
    public static native void attention_hopper_epilogue_store_tail();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:930 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_store_tail();
}
