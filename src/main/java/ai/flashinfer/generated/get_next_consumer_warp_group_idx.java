package ai.flashinfer.generated;

/** Generated from attention/hopper/named_barrier.cuh:32 (function). */
public final class get_next_consumer_warp_group_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_next_consumer_warp_group_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/named_barrier.cuh:32 */
    public static native void attention_hopper_named_barrier_get_next_consumer_warp_group_idx();
}
