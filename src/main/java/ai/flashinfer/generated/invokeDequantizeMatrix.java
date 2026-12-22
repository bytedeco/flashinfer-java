package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:262 (function). */
public final class invokeDequantizeMatrix implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeDequantizeMatrix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:262 */
    public static native void trtllm_common_cudaFp8Utils_invokeDequantizeMatrix();
}
