package ai.flashinfer.generated;

/** Generated from profiler.cuh:22 (function). */
public final class get_block_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_block_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** profiler.cuh:22 */
    public static native void profiler_get_block_idx();
}
