package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:747 (function). */
public final class VariableLengthAttentionSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public VariableLengthAttentionSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:747 */
    public static native void attention_cascade_VariableLengthAttentionSum();
}
