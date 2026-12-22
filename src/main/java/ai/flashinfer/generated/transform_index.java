package ai.flashinfer.generated;

/** Generated from topk.cuh:1037 (function). */
public final class transform_index implements ai.flashinfer.NativeMappable {
    private final long address;
    public transform_index(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1037 */
    public static native void topk_transform_index();
    /** topk.cuh:1068 */
    public static native void topk_transform_index_2();
}
