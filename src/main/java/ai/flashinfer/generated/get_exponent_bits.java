package ai.flashinfer.generated;

/** Generated from vec_dtypes.cuh:187 (function). */
public final class get_exponent_bits implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_exponent_bits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** vec_dtypes.cuh:187 */
    public static native void vec_dtypes_get_exponent_bits();
}
