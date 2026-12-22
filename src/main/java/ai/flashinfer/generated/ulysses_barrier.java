package ai.flashinfer.generated;

/** Generated from comm/ulysses_all_to_all.cuh:67 (function). */
public final class ulysses_barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public ulysses_barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_all_to_all.cuh:67 */
    public static native void comm_ulysses_all_to_all_ulysses_barrier();
}
