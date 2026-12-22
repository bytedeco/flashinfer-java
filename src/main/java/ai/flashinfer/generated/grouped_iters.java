package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:455 (function). */
public final class grouped_iters implements ai.flashinfer.NativeMappable {
    private final long address;
    public grouped_iters(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:455 */
    public static native void comm_ulysses_lowp_grouped_iters();
}
