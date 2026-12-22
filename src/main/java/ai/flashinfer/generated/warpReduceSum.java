package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:79 (function). */
public final class warpReduceSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/reduceKernelUtils.cuh:79 */
    public static native void trtllm_common_reduceKernelUtils_warpReduceSum();
    /** mamba/common.cuh:70 */
    public static native void mamba_common_warpReduceSum();
}
