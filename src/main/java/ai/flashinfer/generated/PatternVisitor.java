package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:151 (class). */
public final class PatternVisitor implements ai.flashinfer.NativeMappable {
    private final long address;
    public PatternVisitor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/detail/common.cuh. */
    public native long func();
    /** megamoe/detail/common.cuh:155 */
    public static native void megamoe_detail_common_PatternVisitor();
}
