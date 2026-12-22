package ai.flashinfer.generated;

/** Generated from sampling.cuh:191 (function). */
public final class DeterministicInclusiveSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeterministicInclusiveSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:191 */
    public static native void sampling_DeterministicInclusiveSum();
}
