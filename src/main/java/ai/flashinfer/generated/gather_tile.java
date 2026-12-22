package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv4_nvfp4/gather.cuh:31 (function). */
public final class gather_tile implements ai.flashinfer.NativeMappable {
    private final long address;
    public gather_tile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/gather.cuh:31 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_nvfp4_gather_gather_tile();
}
