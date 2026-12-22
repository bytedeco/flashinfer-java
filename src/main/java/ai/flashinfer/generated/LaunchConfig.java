package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:739 (class). */
public final class LaunchConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from top_p_renorm_specialized.cuh. */
    public native long cluster_size();
    /** Mapped field from top_p_renorm_specialized.cuh. */
    public native long num_threads();
    /** Mapped field from top_p_renorm_specialized.cuh. */
    public native long min_blocks();
    /** Mapped field from top_p_renorm_specialized.cuh. */
    public native long unroll();
}
