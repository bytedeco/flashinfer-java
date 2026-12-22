package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/kernel_traits.cuh:97 (class). */
public final class SmemTransposeFP8_64x64 implements ai.flashinfer.NativeMappable {
    private final long address;
    public SmemTransposeFP8_64x64(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/quantization/kernel_traits.cuh. */
    public native long tiled_copy_ldsm();
    /** Mapped field from attention/hopper/quantization/kernel_traits.cuh. */
    public native long tiled_copy_stsm();
}
