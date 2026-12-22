package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:33 (class). */
public final class OrderedSequenceBarrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public OrderedSequenceBarrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:64 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_OrderedSequenceBarrier();
}
