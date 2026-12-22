package ai.flashinfer.generated;

/** Generated from trtllm/common.h:204 (function). */
public final class divUp implements ai.flashinfer.NativeMappable {
    private final long address;
    public divUp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:204 */
    public static native void trtllm_common_divUp();
    /** trtllm/common/cudaUtils.h:152 */
    public static native void trtllm_common_cudaUtils_divUp();
}
