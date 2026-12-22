package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:40 (function). */
public final class get_grid_dim implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_grid_dim(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:40 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_get_grid_dim();
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:97 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_get_grid_dim_2();
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:188 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_get_grid_dim_3();
    /** attention/hopper/tile_scheduler.cuh:33 */
    public static native void attention_hopper_tile_scheduler_get_grid_dim();
    /** attention/hopper/tile_scheduler.cuh:103 */
    public static native void attention_hopper_tile_scheduler_get_grid_dim_2();
    /** attention/hopper/tile_scheduler.cuh:225 */
    public static native void attention_hopper_tile_scheduler_get_grid_dim_3();
}
