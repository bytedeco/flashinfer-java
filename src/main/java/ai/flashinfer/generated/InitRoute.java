package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:200 (function). */
public final class InitRoute implements ai.flashinfer.NativeMappable {
    private final long address;
    public InitRoute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:200 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_InitRoute();
}
