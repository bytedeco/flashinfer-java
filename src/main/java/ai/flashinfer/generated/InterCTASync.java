package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:609 (class). */
public final class InterCTASync implements ai.flashinfer.NativeMappable {
    private final long address;
    public InterCTASync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long phase_counter_();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long tidx_();
    /** norm/ln_silu_headers.cuh:611 */
    public static native void norm_ln_silu_headers_InterCTASync();
}
