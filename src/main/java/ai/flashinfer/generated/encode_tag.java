package ai.flashinfer.generated;

/** Generated from profiler.cuh:49 (function). */
public final class encode_tag implements ai.flashinfer.NativeMappable {
    private final long address;
    public encode_tag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** profiler.cuh:49 */
    public static native void profiler_encode_tag();
}
