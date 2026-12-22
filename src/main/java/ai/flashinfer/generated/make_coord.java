package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:70 (function). */
public final class make_coord implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_coord(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:70 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_make_coord();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:139 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_make_coord_2();
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:96 */
    public static native void attention_blackwell_kernel_fmha_tile_scheduler_make_coord();
}
