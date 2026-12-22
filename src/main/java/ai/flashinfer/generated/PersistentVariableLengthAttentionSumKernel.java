package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:478 (function). */
public final class PersistentVariableLengthAttentionSumKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public PersistentVariableLengthAttentionSumKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:478 */
    public static native void attention_cascade_PersistentVariableLengthAttentionSumKernel();
}
