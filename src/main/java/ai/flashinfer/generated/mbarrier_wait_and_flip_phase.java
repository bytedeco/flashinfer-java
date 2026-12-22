package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:357 (function). */
public final class mbarrier_wait_and_flip_phase implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbarrier_wait_and_flip_phase(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:357 */
    public static native void megamoe_detail_ptx_mbarrier_wait_and_flip_phase();
}
