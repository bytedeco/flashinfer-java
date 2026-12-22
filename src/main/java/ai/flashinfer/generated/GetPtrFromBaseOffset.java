package ai.flashinfer.generated;

/** Generated from allocator.h:28 (function). */
public final class GetPtrFromBaseOffset implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetPtrFromBaseOffset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** allocator.h:28 */
    public static native void allocator_GetPtrFromBaseOffset();
}
