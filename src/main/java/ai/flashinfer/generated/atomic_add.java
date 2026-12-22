package ai.flashinfer.generated;

/** Generated from megamoe/detail/ptx.cuh:252 (function). */
public final class atomic_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public atomic_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/ptx.cuh:252 */
    public static native void megamoe_detail_ptx_atomic_add();
    /** megamoe/detail/ptx.cuh:257 */
    public static native void megamoe_detail_ptx_atomic_add_2();
}
