package ai.flashinfer.generated;

/** Generated from exception.h:100 (function). */
public final class emit implements ai.flashinfer.NativeMappable {
    private final long address;
    public emit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** exception.h:100 */
    public static native void exception_emit();
}
