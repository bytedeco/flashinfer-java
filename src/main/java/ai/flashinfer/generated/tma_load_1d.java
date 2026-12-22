package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:363 (function). */
public final class tma_load_1d implements ai.flashinfer.NativeMappable {
    private final long address;
    public tma_load_1d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:363 */
    public static native void megamoe_detail_ptx_tma_load_1d();
}
