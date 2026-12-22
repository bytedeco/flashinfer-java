package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:38 (function). */
public final class host_device_printf implements ai.flashinfer.NativeMappable {
    private final long address;
    public host_device_printf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:38 */
    public static native void megamoe_detail_common_host_device_printf();
}
