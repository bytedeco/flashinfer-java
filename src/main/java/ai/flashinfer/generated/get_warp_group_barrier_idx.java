package ai.flashinfer.generated;

/** Generated from attention/hopper/named_barrier.cuh:28 (function). */
public final class get_warp_group_barrier_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_warp_group_barrier_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/named_barrier.cuh:28 */
    public static native void attention_hopper_named_barrier_get_warp_group_barrier_idx();
}
