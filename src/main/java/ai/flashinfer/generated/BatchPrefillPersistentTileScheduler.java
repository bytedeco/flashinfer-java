package ai.flashinfer.generated;

/** Generated from attention/hopper/tile_scheduler.cuh:79 (class). */
public final class BatchPrefillPersistentTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillPersistentTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/tile_scheduler.cuh. */
    public native long num_qo_heads();
    /** attention/hopper/tile_scheduler.cuh:128 */
    public static native void attention_hopper_tile_scheduler_BatchPrefillPersistentTileScheduler();
}
