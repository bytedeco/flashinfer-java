package ai.flashinfer.generated;

/** Generated from quantization.cuh:145 (function). */
public final class LaunchPerTokenGroupQuant8BitRegister implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchPerTokenGroupQuant8BitRegister(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:145 */
    public static native void quantization_LaunchPerTokenGroupQuant8BitRegister();
}
