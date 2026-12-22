package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:1243 (function). */
public final class BatchMLAPagedAttention implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchMLAPagedAttention(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:1243 */
    public static native void attention_mla_BatchMLAPagedAttention();
}
