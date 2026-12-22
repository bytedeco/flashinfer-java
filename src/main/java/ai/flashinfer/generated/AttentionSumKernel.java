package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:185 (function). */
public final class AttentionSumKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public AttentionSumKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:185 */
    public static native void attention_cascade_AttentionSumKernel();
}
