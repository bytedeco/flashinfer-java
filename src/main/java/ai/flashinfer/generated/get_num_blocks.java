package ai.flashinfer.generated;

/** Generated from profiler.cuh:26 (function). */
public final class get_num_blocks implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_blocks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** profiler.cuh:26 */
    public static native void profiler_get_num_blocks();
}
