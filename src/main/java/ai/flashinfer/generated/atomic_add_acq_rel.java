package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:321 (function). */
public final class atomic_add_acq_rel implements ai.flashinfer.NativeMappable {
    private final long address;
    public atomic_add_acq_rel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:321 */
    public static native void megamoe_detail_ptx_atomic_add_acq_rel();
}
