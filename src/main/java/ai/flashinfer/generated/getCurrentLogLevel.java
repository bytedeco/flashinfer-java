package ai.flashinfer.generated;

/** Generated from trtllm/common.h:163 (function). */
public final class getCurrentLogLevel implements ai.flashinfer.NativeMappable {
    private final long address;
    public getCurrentLogLevel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:163 */
    public static native void trtllm_common_getCurrentLogLevel();
}
