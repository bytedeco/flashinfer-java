package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:141 (function). */
public final class blockAllReduceMax implements ai.flashinfer.NativeMappable {
    private final long address;
    public blockAllReduceMax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/reduceKernelUtils.cuh:141 */
    public static native void trtllm_common_reduceKernelUtils_blockAllReduceMax();
}
