package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaFp8Utils.h:267 (function). */
public final class invokeFakeQuantize implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeFakeQuantize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaFp8Utils.h:267 */
    public static native void trtllm_common_cudaFp8Utils_invokeFakeQuantize();
}
