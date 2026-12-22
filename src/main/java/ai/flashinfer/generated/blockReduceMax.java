package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:116 (function). */
public final class blockReduceMax implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockReduceMax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:116 */
    public static native void comm_ulysses_lowp_blockReduceMax();
    /** comm/trtllm_mnnvl_allreduce.cuh:737 */
    public static native void comm_trtllm_mnnvl_allreduce_blockReduceMax();
    /** trtllm/common/reduceKernelUtils.cuh:119 */
    public static native void trtllm_common_reduceKernelUtils_blockReduceMax();
}
