package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:105 (function). */
public final class prefix_op implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefix_op(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:105 */
    public static native void mamba_seq_chunk_cumsum_prefix_op();
}
