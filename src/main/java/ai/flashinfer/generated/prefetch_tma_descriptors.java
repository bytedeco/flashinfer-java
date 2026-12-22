package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:97 (function). */
public final class prefetch_tma_descriptors implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_tma_descriptors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:97 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_v_prefetch_tma_descriptors();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_k.cuh:120 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_k_prefetch_tma_descriptors();
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_q.cuh:93 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_producer_load_q_prefetch_tma_descriptors();
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:128 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_prefetch_tma_descriptors();
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:236 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_mainloop_prefetch_tma_descriptors();
    /** attention/hopper/sparse_mainloop.cuh:152 */
    public static native void attention_hopper_sparse_mainloop_prefetch_tma_descriptors();
    /** attention/hopper/quantization/mainloop_sparse_load.cuh:152 */
    public static native void attention_hopper_quantization_mainloop_sparse_load_prefetch_tma_descriptors();
    /** attention/hopper/quantization/mainloop_load.cuh:132 */
    public static native void attention_hopper_quantization_mainloop_load_prefetch_tma_descriptors();
    /** attention/hopper/quantization/epilogue.cuh:105 */
    public static native void attention_hopper_quantization_epilogue_prefetch_tma_descriptors();
    /** attention/hopper/epilogue.cuh:148 */
    public static native void attention_hopper_epilogue_prefetch_tma_descriptors();
    /** attention/hopper/mainloop.cuh:133 */
    public static native void attention_hopper_mainloop_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_fwd_epilogue_tma_warpspecialized.hpp:103 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_epilogue_tma_warpspecialized_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_gen_epilogue_warpspecialized.hpp:69 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_epilogue_warpspecialized_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:212 */
    public static native void attention_blackwell_collective_sm100_fmha_fwd_mainloop_tma_warpspecialized_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:214 */
    public static native void attention_blackwell_collective_sm100_fmha_gen_mainloop_warpspecialized_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:77 */
    public static native void attention_blackwell_collective_sm100_fmha_load_cpasync_warpspecialized_prefetch_tma_descriptors();
    /** attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp:126 */
    public static native void attention_blackwell_collective_sm100_fmha_load_tma_warpspecialized_prefetch_tma_descriptors();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1005 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_prefetch_tma_descriptors();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:418 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_prefetch_tma_descriptors();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:780 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_prefetch_tma_descriptors();
}
