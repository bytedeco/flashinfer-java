package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:257 (function). */
public final class invokeQuantizeMatrix implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeQuantizeMatrix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:257 */
    public static native void trtllm_common_cudaFp8Utils_invokeQuantizeMatrix();
}
