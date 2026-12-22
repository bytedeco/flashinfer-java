package ai.flashinfer.generated;

/** Generated from allocator.h:53 (function). */
public final class aligned_alloc implements ai.flashinfer.NativeMappable {
    private final long address;
    public aligned_alloc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** allocator.h:53 */
    public static native void allocator_aligned_alloc();
}
