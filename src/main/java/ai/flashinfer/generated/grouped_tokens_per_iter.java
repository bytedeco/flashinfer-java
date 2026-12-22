package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:434 (function). */
public final class grouped_tokens_per_iter implements ai.flashinfer.NativeMappable {
    private final long address;
    public grouped_tokens_per_iter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:434 */
    public static native void comm_ulysses_lowp_grouped_tokens_per_iter();
}
