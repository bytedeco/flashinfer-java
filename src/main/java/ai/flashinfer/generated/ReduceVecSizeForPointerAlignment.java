package ai.flashinfer.generated;

/** Generated from topk.cuh:1006 (function). */
public final class ReduceVecSizeForPointerAlignment implements ai.flashinfer.NativeMappable {
    private final long address;
    public ReduceVecSizeForPointerAlignment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1006 */
    public static native void topk_ReduceVecSizeForPointerAlignment();
    /** topk.cuh:1062 */
    public static native void topk_ReduceVecSizeForPointerAlignment_2();
}
