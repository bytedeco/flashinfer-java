package ai.flashinfer.generated;

/** Generated from trtllm/common.h:221 (function). */
public final class toStr implements ai.flashinfer.NativeMappable {
    private final long address;
    public toStr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:221 */
    public static native void trtllm_common_toStr();
}
