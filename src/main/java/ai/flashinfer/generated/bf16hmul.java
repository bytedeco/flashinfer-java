package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:142 (function). */
public final class bf16hmul implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16hmul(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:142 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16hmul();
    /** trtllm/common/cudaBf16Fallbacks.cuh:232 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16hmul_2();
    /** trtllm/common/cudaTypeUtils.cuh:204 */
    public static native void trtllm_common_cudaTypeUtils_bf16hmul();
}
