package ai.flashinfer.generated;

/** Generated from trtllm/common/sageQuant.h:55 (function). */
public final class invokeSageQuant implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeSageQuant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/sageQuant.h:55 */
    public static native void trtllm_common_sageQuant_invokeSageQuant();
}
