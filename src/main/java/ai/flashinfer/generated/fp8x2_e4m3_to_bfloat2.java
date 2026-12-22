package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:234 (function). */
public final class fp8x2_e4m3_to_bfloat2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x2_e4m3_to_bfloat2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:234 */
    public static native void trtllm_common_cudaFp8Utils_fp8x2_e4m3_to_bfloat2();
    /** trtllm/common/cudaTypeUtils.cuh:635 */
    public static native void trtllm_common_cudaTypeUtils_fp8x2_e4m3_to_bfloat2();
}
