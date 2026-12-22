package ai.flashinfer.generated;

/** Generated from comm/ulysses_all_to_all.cuh:131 (function). */
public final class ulysses_a2a_aligned_peer implements ai.flashinfer.NativeMappable {
    private final long address;
    public ulysses_a2a_aligned_peer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_all_to_all.cuh:131 */
    public static native void comm_ulysses_all_to_all_ulysses_a2a_aligned_peer();
}
