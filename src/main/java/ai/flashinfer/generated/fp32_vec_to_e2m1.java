package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:519 (function). */
public final class fp32_vec_to_e2m1 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32_vec_to_e2m1(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:519 */
    public static native void comm_trtllm_moe_allreduce_fusion_fp32_vec_to_e2m1();
    /** comm/trtllm_moe_allreduce_fusion.cuh:551 */
    public static native void comm_trtllm_moe_allreduce_fusion_fp32_vec_to_e2m1_2();
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:24 */
    public static native void comm_rdma_moe_alltoall_kernels_precision_fp32_vec_to_e2m1();
    /** comm/trtllm_allreduce_fusion.cuh:708 */
    public static native void comm_trtllm_allreduce_fusion_fp32_vec_to_e2m1();
    /** comm/trtllm_allreduce_fusion.cuh:740 */
    public static native void comm_trtllm_allreduce_fusion_fp32_vec_to_e2m1_2();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:115 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_fp32_vec_to_e2m1();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:141 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_fp32_vec_to_e2m1_2();
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:399 */
    public static native void gemm_nvfp4_smooth_quantize_sm100_fp32_vec_to_e2m1_3();
    /** experimental/resserve/quant_utils.cuh:59 */
    public static native void experimental_resserve_quant_utils_fp32_vec_to_e2m1();
    /** experimental/resserve/kext_pack8.cuh:30 */
    public static native void experimental_resserve_kext_pack8_fp32_vec_to_e2m1();
    /** experimental/resserve/kext_pack8.cuh:47 */
    public static native void experimental_resserve_kext_pack8_fp32_vec_to_e2m1_2();
    /** experimental/resserve/kext_pack8.cuh:79 */
    public static native void experimental_resserve_kext_pack8_fp32_vec_to_e2m1_3();
    /** math.cuh:129 */
    public static native void math_fp32_vec_to_e2m1();
    /** math.cuh:158 */
    public static native void math_fp32_vec_to_e2m1_2();
    /** math.cuh:160 */
    public static native void math_fp32_vec_to_e2m1_3();
    /** math.cuh:163 */
    public static native void math_fp32_vec_to_e2m1_4();
    /** math.cuh:165 */
    public static native void math_fp32_vec_to_e2m1_5();
    /** math.cuh:168 */
    public static native void math_fp32_vec_to_e2m1_6();
    /** math.cuh:170 */
    public static native void math_fp32_vec_to_e2m1_7();
    /** norm/fused_dit_layernorm.cuh:196 */
    public static native void norm_fused_dit_layernorm_fp32_vec_to_e2m1();
}
