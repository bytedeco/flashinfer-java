package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:444 (function). */
public final class grouped_block_threads implements ai.flashinfer.NativeMappable {
    private final long address;
    public grouped_block_threads(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:444 */
    public static native void comm_ulysses_lowp_grouped_block_threads();
}
