package ai.flashinfer.generated;

/** Generated from layout.cuh:40 (function). */
public final class get_qkv_strides implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_qkv_strides(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** layout.cuh:40 */
    public static native void layout_get_qkv_strides();
}
