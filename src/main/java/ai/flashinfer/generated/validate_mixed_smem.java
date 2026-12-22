package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/launch_validation.cuh:8 (function). */
public final class validate_mixed_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public validate_mixed_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/launch_validation.cuh:8 */
    public static native void attention_sparse_mla_sm120_execution_launch_validation_validate_mixed_smem();
}
