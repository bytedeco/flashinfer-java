package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:175 (function). */
public final class bf16exp2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16exp2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:175 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16exp2();
    /** trtllm/common/cudaTypeUtils.cuh:249 */
    public static native void trtllm_common_cudaTypeUtils_bf16exp2();
}
