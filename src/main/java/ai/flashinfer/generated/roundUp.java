package ai.flashinfer.generated;

/** Generated from trtllm/common/cudaUtils.h:168 (function). */
public final class roundUp implements ai.flashinfer.NativeMappable {
    private final long address;
    public roundUp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/cudaUtils.h:168 */
    public static native void trtllm_common_cudaUtils_roundUp();
}
