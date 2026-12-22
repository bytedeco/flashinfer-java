package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:63 (function). */
public final class barrier_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public barrier_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:63 */
    public static native void attention_mla_hopper_barrier_sync();
    /** attention/hopper/named_barrier.cuh:64 */
    public static native void attention_hopper_named_barrier_barrier_sync();
}
