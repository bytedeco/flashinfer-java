package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:31 (function). */
public final class get_block_coord implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_block_coord(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:31 */
    public static native void attention_persistent_get_block_coord();
    /** attention/mla_hopper.cuh:764 */
    public static native void attention_mla_hopper_get_block_coord();
    /** attention/hopper/tile_scheduler.cuh:46 */
    public static native void attention_hopper_tile_scheduler_get_block_coord();
    /** attention/hopper/tile_scheduler.cuh:121 */
    public static native void attention_hopper_tile_scheduler_get_block_coord_2();
    /** attention/hopper/tile_scheduler.cuh:245 */
    public static native void attention_hopper_tile_scheduler_get_block_coord_3();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:66 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_get_block_coord();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:130 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_get_block_coord_2();
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:93 */
    public static native void attention_blackwell_kernel_fmha_tile_scheduler_get_block_coord();
}
