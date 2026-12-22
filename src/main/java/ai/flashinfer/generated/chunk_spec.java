package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:192 (function). */
public final class chunk_spec implements ai.flashinfer.NativeMappable {
    private final long address;
    public chunk_spec(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:192 */
    public static native void comm_ulysses_lowp_chunk_spec();
}
