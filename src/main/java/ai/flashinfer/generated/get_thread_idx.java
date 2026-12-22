package ai.flashinfer.generated;

/** Generated from profiler.cuh:28 (function). */
public final class get_thread_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_thread_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** profiler.cuh:28 */
    public static native void profiler_get_thread_idx();
}
