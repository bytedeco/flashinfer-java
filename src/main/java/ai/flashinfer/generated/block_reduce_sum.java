package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:347 (function). */
public final class block_reduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public block_reduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:347 */
    public static native void comm_trtllm_allreduce_block_reduce_sum();
}
