package ai.flashinfer.generated;

/** Generated from trtllm/common.h:150 (function). */
public final class getLogLevelFromEnv implements ai.flashinfer.NativeMappable {
    private final long address;
    public getLogLevelFromEnv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:150 */
    public static native void trtllm_common_getLogLevelFromEnv();
}
