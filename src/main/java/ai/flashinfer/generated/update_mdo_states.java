package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2083 (function). */
public final class update_mdo_states implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_mdo_states(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2083 */
    public static native void attention_prefill_update_mdo_states();
}
