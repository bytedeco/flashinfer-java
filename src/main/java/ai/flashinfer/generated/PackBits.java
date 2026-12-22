package ai.flashinfer.generated;

/** Generated from quantization.cuh:265 (function). */
public final class PackBits implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackBits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:265 */
    public static native void quantization_PackBits();
}
