package ai.flashinfer.generated;

/** Generated from norm/ln_silu_headers.cuh:148 (class). */
public final class uint8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public uint8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long u();
    /** Mapped field from norm/ln_silu_headers.cuh. */
    public native long v();
}
