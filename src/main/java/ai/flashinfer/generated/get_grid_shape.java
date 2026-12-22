package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/fmha.hpp:98 (function). */
public final class get_grid_shape implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_grid_shape(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/device/fmha.hpp:98 */
    public static native void attention_blackwell_device_fmha_get_grid_shape();
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:176 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_get_grid_shape();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:441 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_get_grid_shape();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:156 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_get_grid_shape();
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:78 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_reduction_get_grid_shape();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:61 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_get_grid_shape();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:122 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_get_grid_shape_2();
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:85 */
    public static native void attention_blackwell_kernel_fmha_tile_scheduler_get_grid_shape();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2145 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_get_grid_shape();
}
