package ai.flashinfer.generated;

/** Generated from quantization.cuh:239 (function). */
public final class SegmentPackBitsKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public SegmentPackBitsKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:239 */
    public static native void quantization_SegmentPackBitsKernel();
}
