package ai.flashinfer.generated;

/** Generated from topk.cuh:231 (function). */
public final class RadixGroupResetStateLastCTA implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixGroupResetStateLastCTA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:231 */
    public static native void topk_RadixGroupResetStateLastCTA();
}
