package ai.flashinfer.generated;

/** Generated from quantization.cuh:164 (function). */
public final class PerTokenGroupQuant8BitRegister implements ai.flashinfer.NativeMappable {
    private final long address;
    public PerTokenGroupQuant8BitRegister(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:164 */
    public static native void quantization_PerTokenGroupQuant8BitRegister();
}
