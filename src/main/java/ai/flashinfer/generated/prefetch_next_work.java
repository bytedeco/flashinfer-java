package ai.flashinfer.generated;

/** Generated from attention/hopper/tile_scheduler.cuh:66 (function). */
public final class prefetch_next_work implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_next_work(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/tile_scheduler.cuh:66 */
    public static native void attention_hopper_tile_scheduler_prefetch_next_work();
    /** attention/hopper/tile_scheduler.cuh:158 */
    public static native void attention_hopper_tile_scheduler_prefetch_next_work_2();
    /** attention/hopper/tile_scheduler.cuh:282 */
    public static native void attention_hopper_tile_scheduler_prefetch_next_work_3();
}
