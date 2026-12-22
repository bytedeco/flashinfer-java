package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:62 (function). */
public final class SeqChunkCumsumKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public SeqChunkCumsumKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:62 */
    public static native void mamba_seq_chunk_cumsum_SeqChunkCumsumKernel();
}
