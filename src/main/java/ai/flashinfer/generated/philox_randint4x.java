package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:116 (function). */
public final class philox_randint4x implements ai.flashinfer.NativeMappable {
    private final long address;
    public philox_randint4x(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:116 */
    public static native void mamba_conversion_philox_randint4x();
}
