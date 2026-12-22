package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:171 (function). */
public final class slots implements ai.flashinfer.NativeMappable {
    private final long address;
    public slots(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:171 */
    public static native void comm_ulysses_lowp_slots();
}
