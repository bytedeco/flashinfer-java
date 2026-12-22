package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:176 (function). */
public final class init_states_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public init_states_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:176 */
    public static native void attention_mla_hopper_init_states_();
    /** attention/mla.cuh:140 */
    public static native void attention_mla_init_states_();
}
