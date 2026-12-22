package ai.flashinfer.generated;

/** Generated from allocator.h:75 (function). */
public final class aligned_alloc_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public aligned_alloc_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** allocator.h:75 */
    public static native void allocator_aligned_alloc_offset();
}
