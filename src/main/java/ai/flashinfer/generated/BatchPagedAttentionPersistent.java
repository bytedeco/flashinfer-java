package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:657 (function). */
public final class BatchPagedAttentionPersistent implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchPagedAttentionPersistent(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:657 */
    public static native void attention_persistent_BatchPagedAttentionPersistent();
}
