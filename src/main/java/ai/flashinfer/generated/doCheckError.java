package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaUtils.h:125 (function). */
public final class doCheckError implements ai.flashinfer.NativeMappable {
    private final long address;
    public doCheckError(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaUtils.h:125 */
    public static native void trtllm_common_cudaUtils_doCheckError();
}
