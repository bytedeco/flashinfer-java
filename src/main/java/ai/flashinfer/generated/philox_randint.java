package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:153 (function). */
public final class philox_randint implements ai.flashinfer.NativeMappable {
    private final long address;
    public philox_randint(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:153 */
    public static native void mamba_conversion_philox_randint();
}
