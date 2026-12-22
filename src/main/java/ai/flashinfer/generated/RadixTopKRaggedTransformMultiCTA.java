package ai.flashinfer.generated;

/** Generated from topk.cuh:2106 (function). */
public final class RadixTopKRaggedTransformMultiCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixTopKRaggedTransformMultiCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:2106 */
    public static native void topk_RadixTopKRaggedTransformMultiCTA();
}
