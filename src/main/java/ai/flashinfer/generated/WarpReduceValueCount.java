package ai.flashinfer.generated;

/** Generated from sampling.cuh:1390 (function). */
public final class WarpReduceValueCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public WarpReduceValueCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:1390 */
    public static native void sampling_WarpReduceValueCount();
}
