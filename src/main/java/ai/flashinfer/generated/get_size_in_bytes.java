package ai.flashinfer.generated;

/** Generated from trtllm/common.h:271 (function). */
public final class get_size_in_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_size_in_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:271 */
    public static native void trtllm_common_get_size_in_bytes();
    /** trtllm/common.h:293 */
    public static native void trtllm_common_get_size_in_bytes_2();
}
