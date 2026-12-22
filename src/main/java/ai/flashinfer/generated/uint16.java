package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:142 (class). */
public final class uint16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public uint16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long u();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long v();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long s();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long t();
}
