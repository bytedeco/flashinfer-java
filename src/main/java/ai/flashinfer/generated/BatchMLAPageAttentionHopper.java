package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:1273 (function). */
public final class BatchMLAPageAttentionHopper implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchMLAPageAttentionHopper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:1273 */
    public static native void attention_mla_hopper_BatchMLAPageAttentionHopper();
}
