package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:339 (function). */
public final class reduce_topk_op implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduce_topk_op(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/reduceKernelUtils.cuh:339 */
    public static native void trtllm_common_reduceKernelUtils_reduce_topk_op();
}
