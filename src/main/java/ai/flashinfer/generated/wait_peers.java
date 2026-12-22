package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:365 (function). */
public final class wait_peers implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_peers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm120_mxfp4_mega_moe.cuh:365 */
    public static native void megamoe_sm120_mxfp4_mega_moe_wait_peers();
}
