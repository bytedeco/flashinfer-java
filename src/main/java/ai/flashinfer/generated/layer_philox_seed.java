package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:102 (function). */
public final class layer_philox_seed implements ai.flashinfer.NativeMappable {
    private final long address;
    public layer_philox_seed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:102 */
    public static native void mamba_conversion_layer_philox_seed();
}
