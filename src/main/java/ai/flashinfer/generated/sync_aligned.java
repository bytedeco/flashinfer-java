package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:18 (function). */
public final class sync_aligned implements ai.flashinfer.NativeMappable {
    private final long address;
    public sync_aligned(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:18 */
    public static native void megamoe_detail_ptx_sync_aligned();
}
