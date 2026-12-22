package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:261 (function). */
public final class convertSRAndStore implements ai.flashinfer.NativeMappable {
    private final long address;
    public convertSRAndStore(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:261 */
    public static native void mamba_conversion_convertSRAndStore();
}
