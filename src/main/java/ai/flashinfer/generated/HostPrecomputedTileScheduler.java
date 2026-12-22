package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/fmha_tile_scheduler.hpp:39 (class). */
public final class HostPrecomputedTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public HostPrecomputedTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:63 */
    public static native void attention_blackwell_kernel_fmha_tile_scheduler_HostPrecomputedTileScheduler();
}
