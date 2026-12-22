package ai.flashinfer.generated;

/** Generated from quantization.cuh:35 (function). */
public final class Quantize8Bit implements ai.flashinfer.NativeMappable {
    private final long address;
    public Quantize8Bit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:35 */
    public static native void quantization_Quantize8Bit();
}
