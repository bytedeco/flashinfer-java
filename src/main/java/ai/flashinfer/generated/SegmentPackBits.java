package ai.flashinfer.generated;

/** Generated from quantization.cuh:277 (function). */
public final class SegmentPackBits implements ai.flashinfer.NativeMappable {
    private final long address;
    public SegmentPackBits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:277 */
    public static native void quantization_SegmentPackBits();
}
