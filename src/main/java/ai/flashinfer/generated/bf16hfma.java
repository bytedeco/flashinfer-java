package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:166 (function). */
public final class bf16hfma implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16hfma(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:166 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16hfma();
    /** trtllm/common/cudaTypeUtils.cuh:237 */
    public static native void trtllm_common_cudaTypeUtils_bf16hfma();
}
