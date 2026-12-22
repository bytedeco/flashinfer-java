package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:248 (class). */
public final class Converter implements ai.flashinfer.NativeMappable {
    private final long address;
    public Converter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long raw();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long x();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long y();
}
