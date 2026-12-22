package ai.flashinfer.generated;

/** Generated from megamoe/sm120_mxfp4_mega_moe.cuh:299 (function). */
public final class wait_ge implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_ge(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/sm120_mxfp4_mega_moe.cuh:299 */
    public static native void megamoe_sm120_mxfp4_mega_moe_wait_ge();
    /** megamoe/sm120_mxfp4_mega_moe.cuh:371 */
    public static native void megamoe_sm120_mxfp4_mega_moe_wait_ge_2();
    /** topk.cuh:145 */
    public static native void topk_wait_ge();
}
