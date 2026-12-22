package ai.flashinfer.generated;

/** Generated from topk.cuh:869 (function). */
public final class RadixCollectIndicesDeterministic implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixCollectIndicesDeterministic(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:869 */
    public static native void topk_RadixCollectIndicesDeterministic();
}
