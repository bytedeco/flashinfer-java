package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:77 (function). */
public final class reduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:77 */
    public static native void attention_sparse_mla_sm120_kernels_dsv32_fp8_resources_reduce();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:185 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_reduce();
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:78 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduce();
    /** norm/ln_silu_headers.cuh:861 */
    public static native void norm_ln_silu_headers_reduce();
    /** norm/ln_silu_headers.cuh:915 */
    public static native void norm_ln_silu_headers_reduce_2();
}
