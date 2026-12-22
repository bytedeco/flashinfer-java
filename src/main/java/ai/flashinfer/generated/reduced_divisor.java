package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1340 (class). */
public final class reduced_divisor implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduced_divisor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long mul_coeff();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long shift_coeff();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long y();
    /** norm/ln_silu_headers.cuh:1344 */
    public static native void norm_ln_silu_headers_reduced_divisor();
    /** norm/ln_silu_headers.cuh:1349 */
    public static native void norm_ln_silu_headers_reduced_divisor_2();
}
