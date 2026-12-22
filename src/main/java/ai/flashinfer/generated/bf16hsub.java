package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:121 (function). */
public final class bf16hsub implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16hsub(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:121 */
    public static native void trtllm_common_cudaBf16Fallbacks_bf16hsub();
}
