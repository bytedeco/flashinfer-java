package ai.flashinfer.generated;

/** Generated from attention/heap.h:40 (function). */
public final class insert implements ai.flashinfer.NativeMappable {
    private final long address;
    public insert(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/heap.h:40 */
    public static native void attention_heap_insert();
    /** trtllm/common/reduceKernelUtils.cuh:302 */
    public static native void trtllm_common_reduceKernelUtils_insert();
    /** trtllm/common/reduceKernelUtils.cuh:352 */
    public static native void trtllm_common_reduceKernelUtils_insert_2();
}
