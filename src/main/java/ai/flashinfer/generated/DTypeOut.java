package ai.flashinfer.generated;

/** Generated from quantization.cuh:38 (function). */
public final class DTypeOut implements ai.flashinfer.NativeMappable {
    private final long address;
    public DTypeOut(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:38 */
    public static native void quantization_DTypeOut();
}
