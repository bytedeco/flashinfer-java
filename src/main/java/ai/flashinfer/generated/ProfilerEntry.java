package ai.flashinfer.generated;

/** Generated from profiler.cuh:61 (class). */
public final class ProfilerEntry implements ai.flashinfer.NativeMappable {
    private final long address;
    public ProfilerEntry(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from profiler.cuh. */
    public native long nblocks();
    /** Mapped field from profiler.cuh. */
    public native long ngroups();
}
