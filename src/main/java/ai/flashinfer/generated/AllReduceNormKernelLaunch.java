package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1520 (function). */
public final class AllReduceNormKernelLaunch implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceNormKernelLaunch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1520 */
    public static native void comm_trtllm_allreduce_AllReduceNormKernelLaunch();
}
