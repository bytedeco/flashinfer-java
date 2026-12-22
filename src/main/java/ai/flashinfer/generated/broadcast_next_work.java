package ai.flashinfer.generated;

/** Generated from attention/hopper/tile_scheduler.cuh:69 (function). */
public final class broadcast_next_work implements ai.flashinfer.NativeMappable {
    private final long address;
    public broadcast_next_work(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/tile_scheduler.cuh:69 */
    public static native void attention_hopper_tile_scheduler_broadcast_next_work();
    /** attention/hopper/tile_scheduler.cuh:161 */
    public static native void attention_hopper_tile_scheduler_broadcast_next_work_2();
    /** attention/hopper/tile_scheduler.cuh:285 */
    public static native void attention_hopper_tile_scheduler_broadcast_next_work_3();
}
