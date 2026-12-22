package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:26 (function). */
public final class exchange implements ai.flashinfer.NativeMappable {
    private final long address;
    public exchange(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:26 */
    public static native void megamoe_detail_ptx_exchange();
}
