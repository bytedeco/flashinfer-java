package ai.flashinfer.generated;

/** Generated from topk.cuh:1024 (function). */
public final class get_input_stride implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_input_stride(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1024 */
    public static native void topk_get_input_stride();
    /** topk.cuh:1055 */
    public static native void topk_get_input_stride_2();
}
