package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:509 (function). */
public final class load_tail implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_tail(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:509 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_mainloop_load_tail();
    /** attention/hopper/sparse_mainloop.cuh:437 */
    public static native void attention_hopper_sparse_mainloop_load_tail();
    /** attention/hopper/quantization/mainloop_sparse_load.cuh:457 */
    public static native void attention_hopper_quantization_mainloop_sparse_load_load_tail();
    /** attention/hopper/quantization/mainloop_load.cuh:305 */
    public static native void attention_hopper_quantization_mainloop_load_load_tail();
    /** attention/hopper/mainloop.cuh:254 */
    public static native void attention_hopper_mainloop_load_tail();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1434 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_load_tail();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1443 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_load_tail_2();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:514 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_load_tail();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:1182 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_load_tail();
}
