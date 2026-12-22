package ai.flashinfer.generated;

/** Generated from math.cuh:80 (function). */
public final class mul implements ai.flashinfer.NativeMappable {
    private final long address;
    public mul(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:80 */
    public static native void math_mul();
    /** trtllm/fmha/kernelUtils.h:53 */
    public static native void trtllm_fmha_kernelUtils_mul();
    /** trtllm/common/cudaTypeUtils.cuh:195 */
    public static native void trtllm_common_cudaTypeUtils_mul();
    /** trtllm/common/cudaTypeUtils.cuh:202 */
    public static native void trtllm_common_cudaTypeUtils_mul_2();
    /** trtllm/common/cudaTypeUtils.cuh:206 */
    public static native void trtllm_common_cudaTypeUtils_mul_3();
}
