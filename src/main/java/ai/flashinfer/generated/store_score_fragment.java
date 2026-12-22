package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/memory.cuh:144 (function). */
public final class store_score_fragment implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_score_fragment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/memory.cuh:144 */
    public static native void attention_mla_swa_sm90_device_memory_store_score_fragment();
}
