package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:801 (function). */
public final class blockReduceSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:801 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceSum();
    /** trtllm/common/reduceKernelUtils.cuh:90 */
    public static native void trtllm_common_reduceKernelUtils_blockReduceSum();
}
