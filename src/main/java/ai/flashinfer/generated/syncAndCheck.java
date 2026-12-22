package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaUtils.h:142 (function). */
public final class syncAndCheck implements ai.flashinfer.NativeMappable {
    private final long address;
    public syncAndCheck(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaUtils.h:142 */
    public static native void trtllm_common_cudaUtils_syncAndCheck();
}
