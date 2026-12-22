package ai.flashinfer.generated;

/** Generated from sampling.cuh:1405 (function). */
public final class WarpSelectLane implements ai.flashinfer.NativeMappable {
    private final long address;
    public WarpSelectLane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1405 */
    public static native void sampling_WarpSelectLane();
}
