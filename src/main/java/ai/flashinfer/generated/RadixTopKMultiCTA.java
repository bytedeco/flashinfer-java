package ai.flashinfer.generated;

/** Generated from topk.cuh:2211 (function). */
public final class RadixTopKMultiCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixTopKMultiCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:2211 */
    public static native void topk_RadixTopKMultiCTA();
}
