package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:85 (function). */
public final class block_threads implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_threads(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:85 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_block_threads();
}
