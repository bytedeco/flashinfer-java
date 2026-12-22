package ai.flashinfer.generated;

/** Generated from attention/state.cuh:74 (function). */
public final class normalize implements ai.flashinfer.NativeMappable {
    private final long address;
    public normalize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/state.cuh:74 */
    public static native void attention_state_normalize();
}
