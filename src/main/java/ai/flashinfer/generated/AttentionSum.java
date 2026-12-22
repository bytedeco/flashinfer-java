package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:679 (function). */
public final class AttentionSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public AttentionSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:679 */
    public static native void attention_cascade_AttentionSum();
}
