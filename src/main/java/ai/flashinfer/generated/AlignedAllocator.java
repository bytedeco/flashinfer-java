package ai.flashinfer.generated;

/** Generated from allocator.h:32 (class). */
public final class AlignedAllocator implements ai.flashinfer.NativeMappable {
    private final long address;
    public AlignedAllocator(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from allocator.h. */
    public native long remaining_space();
    /** Mapped field from allocator.h. */
    public native long allocated_space();
    /** Mapped field from allocator.h. */
    public native long count_only();
    /** Mapped field from allocator.h. */
    public native long result();
    /** Mapped field from allocator.h. */
    public native long nullptr();
    /** Mapped field from allocator.h. */
    public native long result_2();
    /** allocator.h:47 */
    public static native void allocator_AlignedAllocator();
}
