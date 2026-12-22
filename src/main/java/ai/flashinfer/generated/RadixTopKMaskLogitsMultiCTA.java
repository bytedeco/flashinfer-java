package ai.flashinfer.generated;

/** Generated from topk.cuh:1531 (function). */
public final class RadixTopKMaskLogitsMultiCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixTopKMaskLogitsMultiCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1531 */
    public static native void topk_RadixTopKMaskLogitsMultiCTA();
}
