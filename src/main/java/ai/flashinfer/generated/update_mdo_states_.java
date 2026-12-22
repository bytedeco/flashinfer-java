package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:489 (function). */
public final class update_mdo_states_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_mdo_states_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:489 */
    public static native void attention_mla_update_mdo_states_();
}
