package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:267 (function). */
public final class warpgroup_fence_frag implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpgroup_fence_frag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:267 */
    public static native void attention_hopper_warpgroup_fence_frag();
}
