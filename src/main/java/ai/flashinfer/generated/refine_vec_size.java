package ai.flashinfer.generated;

/** Generated from topk.cuh:1027 (function). */
public final class refine_vec_size implements ai.flashinfer.NativeMappable {
    private final long address;
    public refine_vec_size(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1027 */
    public static native void topk_refine_vec_size();
    /** topk.cuh:1059 */
    public static native void topk_refine_vec_size_2();
}
