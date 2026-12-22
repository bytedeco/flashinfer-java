package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1567 (class). */
public final class BlockScaleRowHelper implements ai.flashinfer.NativeMappable {
    private final long address;
    public BlockScaleRowHelper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long sf_out();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long sf_out_2();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long sf_out_3();
    /** norm/ln_silu_headers.cuh:1589 */
    public static native void norm_ln_silu_headers_BlockScaleRowHelper();
    /** norm/ln_silu_headers.cuh:1859 */
    public static native void norm_ln_silu_headers_BlockScaleRowHelper_2();
}
