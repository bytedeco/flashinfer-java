package ai.flashinfer.generated;

/** Generated from topk.cuh:95 (function). */
public final class red_release implements ai.flashinfer.NativeMappable {
    private final long address;
    public red_release(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:95 */
    public static native void topk_red_release();
}
