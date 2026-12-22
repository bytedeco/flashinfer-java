package ai.flashinfer.generated;

/** Generated from topk.cuh:1968 (function). */
public final class RadixTopKPageTableTransformMultiCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixTopKPageTableTransformMultiCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1968 */
    public static native void topk_RadixTopKPageTableTransformMultiCTA();
}
