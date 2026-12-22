package ai.flashinfer.generated;

/** Generated from trtllm/common.h:43 (function). */
public final class cuErrCheck_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public cuErrCheck_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:43 */
    public static native void trtllm_common_cuErrCheck_();
}
