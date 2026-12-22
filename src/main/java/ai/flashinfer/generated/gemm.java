package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:123 (function). */
public final class gemm implements ai.flashinfer.NativeMappable {
    private final long address;
    public gemm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:123 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_warpgroup_gemm();
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:675 */
    public static native void attention_sparse_mla_sm120_kernels_cute_prefill_prefill_fp8_gemm();
    /** attention/hopper/utils.cuh:155 */
    public static native void attention_hopper_utils_gemm();
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:90 */
    public static native void gemm_mxfp8_gemm_cutlass_template_sm120_gemm();
    /** gemm/bf16_gemm_cutlass.h:33 */
    public static native void gemm_bf16_gemm_cutlass_gemm();
    /** gemm/bf16_gemm_cutlass.h:48 */
    public static native void gemm_bf16_gemm_cutlass_gemm_2();
    /** gemm/fp8_gemm_cutlass.h:33 */
    public static native void gemm_fp8_gemm_cutlass_gemm();
    /** gemm/fp8_gemm_cutlass.h:49 */
    public static native void gemm_fp8_gemm_cutlass_gemm_2();
    /** gemm/fp4_gemm_cutlass.h:47 */
    public static native void gemm_fp4_gemm_cutlass_gemm();
    /** gemm/fp4_gemm_cutlass.h:68 */
    public static native void gemm_fp4_gemm_cutlass_gemm_2();
    /** gemm/mxfp8_gemm_cutlass.h:46 */
    public static native void gemm_mxfp8_gemm_cutlass_gemm();
    /** gemm/mxfp8_gemm_cutlass.h:67 */
    public static native void gemm_mxfp8_gemm_cutlass_gemm_2();
}
