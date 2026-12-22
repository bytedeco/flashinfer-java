package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:1191 (function). */
public final class wait_chunk implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_chunk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1191 */
    public static native void megamoe_sm120_mxfp4_mega_moe_wait_chunk();
}
