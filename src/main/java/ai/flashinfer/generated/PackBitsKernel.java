package ai.flashinfer.generated;

/** Generated from quantization.cuh:213 (function). */
public final class PackBitsKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackBitsKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:213 */
    public static native void quantization_PackBitsKernel();
}
