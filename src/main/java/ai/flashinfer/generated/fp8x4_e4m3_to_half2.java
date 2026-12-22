package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:241 (function). */
public final class fp8x4_e4m3_to_half2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp8x4_e4m3_to_half2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:241 */
    public static native void trtllm_common_cudaFp8Utils_fp8x4_e4m3_to_half2();
}
