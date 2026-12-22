package ai.flashinfer.generated;

/** Generated from mamba/seq_chunk_cumsum.cuh:163 (function). */
public final class InitTileStateKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public InitTileStateKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/seq_chunk_cumsum.cuh:163 */
    public static native void mamba_seq_chunk_cumsum_InitTileStateKernel();
}
