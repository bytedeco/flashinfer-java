package ai.flashinfer.generated;

/** Generated from sampling.cuh:823 (function). */
public final class aggregate implements ai.flashinfer.NativeMappable {
    private final long address;
    public aggregate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:823 */
    public static native void sampling_aggregate();
}
