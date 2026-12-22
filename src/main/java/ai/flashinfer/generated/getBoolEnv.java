package ai.flashinfer.generated;

/** Generated from trtllm/common.h:195 (function). */
public final class getBoolEnv implements ai.flashinfer.NativeMappable {
    private final long address;
    public getBoolEnv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:195 */
    public static native void trtllm_common_getBoolEnv();
}
