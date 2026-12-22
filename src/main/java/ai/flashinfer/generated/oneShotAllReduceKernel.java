package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1161 (function). */
public final class oneShotAllReduceKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public oneShotAllReduceKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1161 */
    public static native void comm_trtllm_allreduce_oneShotAllReduceKernel();
}
