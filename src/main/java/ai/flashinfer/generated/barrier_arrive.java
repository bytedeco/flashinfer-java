package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:59 (function). */
public final class barrier_arrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public barrier_arrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:59 */
    public static native void attention_mla_hopper_barrier_arrive();
    /** attention/hopper/named_barrier.cuh:70 */
    public static native void attention_hopper_named_barrier_barrier_arrive();
}
