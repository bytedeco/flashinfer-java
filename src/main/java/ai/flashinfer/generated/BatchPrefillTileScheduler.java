package ai.flashinfer.generated;

/** Generated from attention/hopper/tile_scheduler.cuh:201 (class). */
public final class BatchPrefillTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPrefillTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/tile_scheduler.cuh. */
    public native long num_qo_heads();
    /** attention/hopper/tile_scheduler.cuh:252 */
    public static native void attention_hopper_tile_scheduler_BatchPrefillTileScheduler();
}
