package ai.flashinfer.generated;

/** Generated from quantization.cuh:52 (function). */
public final class RoundUpToPowerOfTwo implements ai.flashinfer.NativeMappable {
    private final long address;
    public RoundUpToPowerOfTwo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:52 */
    public static native void quantization_RoundUpToPowerOfTwo();
}
