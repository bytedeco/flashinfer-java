package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:103 (class). */
public final class OrderedSequenceBarrierStart implements ai.flashinfer.NativeMappable {
    private final long address;
    public OrderedSequenceBarrierStart(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:135 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_OrderedSequenceBarrierStart();
}
