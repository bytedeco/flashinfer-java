package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:376 (function). */
public final class tma_store_1d implements ai.flashinfer.NativeMappable {
    private final long address;
    public tma_store_1d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:376 */
    public static native void megamoe_detail_ptx_tma_store_1d();
}
