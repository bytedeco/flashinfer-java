package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2367 (function). */
public final class threadblock_sync_mdo_states implements ai.flashinfer.NativeMappable {
    private final long address;
    public threadblock_sync_mdo_states(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2367 */
    public static native void attention_prefill_threadblock_sync_mdo_states();
}
