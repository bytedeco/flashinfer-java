package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:184 (function). */
public final class h2exp implements ai.flashinfer.NativeMappable {
    private final long address;
    public h2exp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:184 */
    public static native void trtllm_common_cudaBf16Fallbacks_h2exp();
    /** trtllm/common/cudaTypeUtils.cuh:243 */
    public static native void trtllm_common_cudaTypeUtils_h2exp();
}
