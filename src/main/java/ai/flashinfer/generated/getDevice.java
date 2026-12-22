package ai.flashinfer.generated;

/** Generated from trtllm/common.h:76 (function). */
public final class getDevice implements ai.flashinfer.NativeMappable {
    private final long address;
    public getDevice(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:76 */
    public static native void trtllm_common_getDevice();
}
