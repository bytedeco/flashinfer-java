package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:275 (function). */
public final class invokeComputeScalesAndQuantizeMatrix implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeComputeScalesAndQuantizeMatrix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:275 */
    public static native void trtllm_common_cudaFp8Utils_invokeComputeScalesAndQuantizeMatrix();
}
