package ai.flashinfer.generated;

/** Generated from topk.cuh:2338 (function). */
public final class ToOrdered implements ai.flashinfer.NativeMappable {
    private final long address;
    public ToOrdered(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:2338 */
    public static native void topk_ToOrdered();
    /** topk.cuh:2356 */
    public static native void topk_ToOrdered_2();
    /** topk.cuh:2372 */
    public static native void topk_ToOrdered_3();
    /** topk_common.cuh:34 */
    public static native void topk_common_ToOrdered();
    /** topk_common.cuh:60 */
    public static native void topk_common_ToOrdered_2();
    /** topk_common.cuh:86 */
    public static native void topk_common_ToOrdered_3();
}
