package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:37 (function). */
public final class lower_bound_seq_id implements ai.flashinfer.NativeMappable {
    private final long address;
    public lower_bound_seq_id(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:37 */
    public static native void mamba_seq_chunk_cumsum_lower_bound_seq_id();
}
