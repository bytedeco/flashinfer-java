package ai.flashinfer.generated;

/** Generated from sampling.cuh:2465 (function). */
public final class ChainSpeculativeSampling implements ai.flashinfer.NativeMappable {
    private final long address;
    public ChainSpeculativeSampling(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:2465 */
    public static native void sampling_ChainSpeculativeSampling();
}
