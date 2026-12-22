package ai.flashinfer.generated;

/** Generated from profiler.cuh:55 (function). */
public final class get_timestamp implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_timestamp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** profiler.cuh:55 */
    public static native void profiler_get_timestamp();
}
