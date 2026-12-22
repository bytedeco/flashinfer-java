package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:337 (function). */
public final class mbarrier_arrive_and_set_tx implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_arrive_and_set_tx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:337 */
    public static native void megamoe_detail_ptx_mbarrier_arrive_and_set_tx();
}
