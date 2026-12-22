package ai.flashinfer.generated;

/** Generated from vec_dtypes.cuh:766 (function). */
public final class cast_store_impl implements ai.flashinfer.NativeMappable {
    private final long address;
    public cast_store_impl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** vec_dtypes.cuh:766 */
    public static native void vec_dtypes_cast_store_impl();
}
