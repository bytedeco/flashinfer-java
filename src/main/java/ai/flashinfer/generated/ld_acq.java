package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:238 (function). */
public final class ld_acq implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_acq(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:238 */
    public static native void megamoe_detail_ptx_ld_acq();
}
