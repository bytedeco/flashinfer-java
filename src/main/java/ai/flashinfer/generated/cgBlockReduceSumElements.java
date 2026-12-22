package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:264 (function). */
public final class cgBlockReduceSumElements implements ai.flashinfer.NativeMappable {
    private final long address;
    public cgBlockReduceSumElements(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/reduceKernelUtils.cuh:264 */
    public static native void trtllm_common_reduceKernelUtils_cgBlockReduceSumElements();
}
