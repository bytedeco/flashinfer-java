package ai.flashinfer.generated;

/** Generated from attention/cascade.cuh:145 (function). */
public final class warp_sync_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_sync_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cascade.cuh:145 */
    public static native void attention_cascade_warp_sync_state();
}
