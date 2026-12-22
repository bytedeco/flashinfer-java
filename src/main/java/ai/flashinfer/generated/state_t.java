package ai.flashinfer.generated;

/** Generated from attention/state.cuh:28 (class). */
public final class state_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public state_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/state.cuh. */
    public native long o();
    /** Mapped field from attention/state.cuh. */
    public native long m();
    /** Mapped field from attention/state.cuh. */
    public native long d();
    /** attention/state.cuh:42 */
    public static native void attention_state_state_t();
}
