package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1800 (function). */
public final class LaunchQTokenKvBlockSparseMetadataKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchQTokenKvBlockSparseMetadataKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1800 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_LaunchQTokenKvBlockSparseMetadataKernel();
}
