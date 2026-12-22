package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:41 (class). */
public final class Sm100MlaIndividualTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100MlaIndividualTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp. */
    public native long grid();
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:48 */
    public static native void attention_blackwell_kernel_sm100_mla_tile_scheduler_Sm100MlaIndividualTileScheduler();
}
