package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:22 (function). */
public final class sync_unaligned implements ai.flashinfer.NativeMappable {
    private final long address;
    public sync_unaligned(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:22 */
    public static native void megamoe_detail_ptx_sync_unaligned();
}
