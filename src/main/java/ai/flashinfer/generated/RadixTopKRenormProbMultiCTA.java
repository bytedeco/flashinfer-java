package ai.flashinfer.generated;

/** Generated from topk.cuh:1881 (function). */
public final class RadixTopKRenormProbMultiCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixTopKRenormProbMultiCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1881 */
    public static native void topk_RadixTopKRenormProbMultiCTA();
}
