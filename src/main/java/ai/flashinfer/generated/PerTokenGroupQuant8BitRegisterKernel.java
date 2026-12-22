package ai.flashinfer.generated;

/** Generated from quantization.cuh:66 (function). */
public final class PerTokenGroupQuant8BitRegisterKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public PerTokenGroupQuant8BitRegisterKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:66 */
    public static native void quantization_PerTokenGroupQuant8BitRegisterKernel();
}
