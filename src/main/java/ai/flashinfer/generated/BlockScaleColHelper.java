package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:1569 (class). */
public final class BlockScaleColHelper implements ai.flashinfer.NativeMappable {
    private final long address;
    public BlockScaleColHelper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long sf_out();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long z_col_scaled();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long sf_out_2();
    /** norm/ln_silu_headers.cuh:1674 */
    public static native void norm_ln_silu_headers_BlockScaleColHelper();
}
