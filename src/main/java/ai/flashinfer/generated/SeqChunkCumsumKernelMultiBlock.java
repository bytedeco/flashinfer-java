package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:89 (function). */
public final class SeqChunkCumsumKernelMultiBlock implements ai.flashinfer.NativeMappable {
    private final long address;
    public SeqChunkCumsumKernelMultiBlock(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:89 */
    public static native void mamba_seq_chunk_cumsum_SeqChunkCumsumKernelMultiBlock();
}
