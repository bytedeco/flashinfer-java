package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:41 (function). */
public final class acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:41 */
    public static native void attention_sparse_mla_sm120_pipeline_stage_contracts_acquire();
}
