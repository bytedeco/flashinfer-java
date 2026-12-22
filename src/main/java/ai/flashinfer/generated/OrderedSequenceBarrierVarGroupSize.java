package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:179 (class). */
public final class OrderedSequenceBarrierVarGroupSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public OrderedSequenceBarrierVarGroupSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long group_id();
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:209 */
    public static native void attention_sm120_nvfp4_attention_sm120_primitives_barrier_OrderedSequenceBarrierVarGroupSize();
}
