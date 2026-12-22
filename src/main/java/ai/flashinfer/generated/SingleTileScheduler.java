package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:26 (class). */
public final class SingleTileScheduler implements ai.flashinfer.NativeMappable {
    private final long address;
    public SingleTileScheduler(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/tile_scheduler.cuh:53 */
    public static native void attention_hopper_tile_scheduler_SingleTileScheduler();
}
