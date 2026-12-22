package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:108 (function). */
public final class bf16hsub2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16hsub2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:108 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16hsub2();
    /** trtllm/common/cudaTypeUtils.cuh:168 */
    public static native void trtllm_common_cudaTypeUtils_bf16hsub2();
}
