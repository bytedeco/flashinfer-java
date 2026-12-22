package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaBf16Fallbacks.cuh:190 (function). */
public final class make_bfloat162 implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_bfloat162(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaBf16Fallbacks.cuh:190 */
    public static native void trtllm_common_cudaBf16Fallbacks_make_bfloat162();
    /** vec_dtypes.cuh:71 */
    public static native void vec_dtypes_make_bfloat162();
}
