package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:270 (function). */
public final class invokeComputeFP8QuantizeScale implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeComputeFP8QuantizeScale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:270 */
    public static native void trtllm_common_cudaFp8Utils_invokeComputeFP8QuantizeScale();
}
