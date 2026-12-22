package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1274 (function). */
public final class operator implements ai.flashinfer.NativeMappable {
    private final long address;
    public operator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1274 */
    public static native void comm_trtllm_allreduce_fusion_operator();
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:156 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_operator();
    /** attention/hopper/attention_updater.cuh:21 */
    public static native void attention_hopper_attention_updater_operator();
    /** attention/hopper/attention_updater.cuh:27 */
    public static native void attention_hopper_attention_updater_operator_2();
    /** attention/hopper/attention_updater.cuh:32 */
    public static native void attention_hopper_attention_updater_operator_3();
    /** attention/blackwell/device/sm100_mla.hpp:323 */
    public static native void attention_blackwell_device_sm100_mla_operator();
    /** attention/blackwell/device/sm100_mla.hpp:334 */
    public static native void attention_blackwell_device_sm100_mla_operator_2();
    /** attention/blackwell/device/fmha.hpp:233 */
    public static native void attention_blackwell_device_fmha_operator();
    /** attention/blackwell/device/fmha.hpp:244 */
    public static native void attention_blackwell_device_fmha_operator_2();
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:234 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_operator();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:475 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_operator();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:808 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_operator_2();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:178 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_operator();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:90 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_operator();
    /** attention/blackwell/kernel/gather_tensor.hpp:51 */
    public static native void attention_blackwell_kernel_gather_tensor_operator();
    /** attention/blackwell/kernel/gather_tensor.hpp:67 */
    public static native void attention_blackwell_kernel_gather_tensor_operator_2();
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:101 */
    public static native void gemm_mxfp8_gemm_cutlass_template_sm120_operator();
    /** gemm/mxfp8_gemm_cutlass_template.h:251 */
    public static native void gemm_mxfp8_gemm_cutlass_template_operator();
    /** gemm/mxfp8_gemm_template_sm120.h:128 */
    public static native void gemm_mxfp8_gemm_template_sm120_operator();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2158 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_operator();
    /** gemm/bf16_gemm_cutlass_template.h:158 */
    public static native void gemm_bf16_gemm_cutlass_template_operator();
    /** gemm/fp4_gemm_cutlass_template_sm103.h:427 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_operator();
    /** gemm/fp4_gemm_cutlass_template.h:249 */
    public static native void gemm_fp4_gemm_cutlass_template_operator();
    /** gemm/fp8_gemm_cutlass_template.h:183 */
    public static native void gemm_fp8_gemm_cutlass_template_operator();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:80 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_operator();
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:92 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_operator_2();
    /** gemm/bmm_fp8.cuh:69 */
    public static native void gemm_bmm_fp8_operator();
    /** gemm/mxfp8_gemm_template_sm100.h:152 */
    public static native void gemm_mxfp8_gemm_template_sm100_operator();
    /** gemm/fp4_gemm_cutlass_template_sm120.h:254 */
    public static native void gemm_fp4_gemm_cutlass_template_sm120_operator();
    /** gemm/fp4_gemm_template_sm100.h:175 */
    public static native void gemm_fp4_gemm_template_sm100_operator();
    /** gemm/fp4_gemm_template_sm103.h:158 */
    public static native void gemm_fp4_gemm_template_sm103_operator();
    /** megamoe/detail/common.cuh:285 */
    public static native void megamoe_detail_common_operator();
    /** megamoe/detail/common.cuh:289 */
    public static native void megamoe_detail_common_operator_2();
    /** megamoe/detail/common.cuh:293 */
    public static native void megamoe_detail_common_operator_3();
    /** megamoe/detail/common.cuh:297 */
    public static native void megamoe_detail_common_operator_4();
    /** megamoe/detail/common.cuh:301 */
    public static native void megamoe_detail_common_operator_5();
    /** topk.cuh:828 */
    public static native void topk_operator();
    /** math.cuh:61 */
    public static native void math_operator();
    /** math.cuh:66 */
    public static native void math_operator_2();
    /** math.cuh:73 */
    public static native void math_operator_3();
    /** sampling.cuh:130 */
    public static native void sampling_operator();
    /** sampling.cuh:136 */
    public static native void sampling_operator_2();
    /** sampling.cuh:741 */
    public static native void sampling_operator_3();
    /** trtllm/fmha/decoder_impl_common.h:84 */
    public static native void trtllm_fmha_decoder_impl_common_operator();
    /** trtllm/fmha/decoder_impl_common.h:117 */
    public static native void trtllm_fmha_decoder_impl_common_operator_2();
    /** trtllm/fmha/decoder_impl_common.h:166 */
    public static native void trtllm_fmha_decoder_impl_common_operator_3();
    /** mamba/seq_chunk_cumsum.cuh:25 */
    public static native void mamba_seq_chunk_cumsum_operator();
    /** norm/fused_dit_layernorm.cuh:513 */
    public static native void norm_fused_dit_layernorm_operator();
    /** norm/ln_silu_headers.cuh:393 */
    public static native void norm_ln_silu_headers_operator();
}
