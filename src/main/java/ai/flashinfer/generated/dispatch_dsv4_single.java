package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/prefill_launch.cuh:322 (function). */
public final class dispatch_dsv4_single implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_dsv4_single(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:322 */
    public static native void attention_sparse_mla_sm120_execution_prefill_launch_dispatch_dsv4_single();
}
