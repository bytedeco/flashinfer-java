package ai.flashinfer.generated;

/** Generated from topk.cuh:416 (function). */
public final class RadixSuffixSum implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixSuffixSum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:416 */
    public static native void topk_RadixSuffixSum();
}
