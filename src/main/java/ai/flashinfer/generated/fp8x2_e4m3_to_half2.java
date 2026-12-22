package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:250 (function). */
public final class fp8x2_e4m3_to_half2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x2_e4m3_to_half2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:250 */
    public static native void trtllm_common_cudaFp8Utils_fp8x2_e4m3_to_half2();
    /** trtllm/common/cudaTypeUtils.cuh:591 */
    public static native void trtllm_common_cudaTypeUtils_fp8x2_e4m3_to_half2();
}
