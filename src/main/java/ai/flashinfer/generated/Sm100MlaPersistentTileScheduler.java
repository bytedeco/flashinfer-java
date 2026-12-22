package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:81 (class). */
public final class Sm100MlaPersistentTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100MlaPersistentTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long num_blocks();
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long divmod_m_block();
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long divmod_b();
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long divmod_split_kv();
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long hw_info();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:93 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_Sm100MlaPersistentTileScheduler();
}
