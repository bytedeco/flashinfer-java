package ai.flashinfer.generated;

/** Generated from trtllm/common.h:131 (function). */
public final class parseLogLevel implements ai.flashinfer.NativeMappable {
    private final long address;
    public parseLogLevel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:131 */
    public static native void trtllm_common_parseLogLevel();
}
