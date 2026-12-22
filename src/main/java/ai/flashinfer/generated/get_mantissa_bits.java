package ai.flashinfer.generated;

/** Generated from vec_dtypes.cuh:200 (function). */
public final class get_mantissa_bits implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_mantissa_bits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** vec_dtypes.cuh:200 */
    public static native void vec_dtypes_get_mantissa_bits();
}
