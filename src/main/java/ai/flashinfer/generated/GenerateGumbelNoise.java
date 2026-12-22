package ai.flashinfer.generated;

/** Generated from sampling.cuh:681 (function). */
public final class GenerateGumbelNoise implements ai.flashinfer.NativeMappable {
    private final long address;
    public GenerateGumbelNoise(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:681 */
    public static native void sampling_GenerateGumbelNoise();
}
