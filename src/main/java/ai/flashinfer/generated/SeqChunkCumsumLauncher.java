package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:193 (function). */
public final class SeqChunkCumsumLauncher implements ai.flashinfer.NativeMappable {
    private final long address;
    public SeqChunkCumsumLauncher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:193 */
    public static native void mamba_seq_chunk_cumsum_SeqChunkCumsumLauncher();
}
