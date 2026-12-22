package ai.flashinfer.generated;

/** Generated from quantization.cuh:158 (function). */
public final class blocks implements ai.flashinfer.NativeMappable {
    private final long address;
    public blocks(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** quantization.cuh:158 */
    public static native void quantization_blocks();
}
