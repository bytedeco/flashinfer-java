package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:269 (function). */
public final class atomic_add_rel implements ai.flashinfer.NativeMappable {
    private final long address;
    public atomic_add_rel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:269 */
    public static native void megamoe_detail_ptx_atomic_add_rel();
}
