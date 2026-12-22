package ai.flashinfer.generated;

/** Generated from allocator.h:96 (function). */
public final class num_allocated_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public num_allocated_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** allocator.h:96 */
    public static native void allocator_num_allocated_bytes();
}
