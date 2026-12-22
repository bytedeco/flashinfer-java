package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/traits.cuh:1 (class). */
public final class Traits implements ai.flashinfer.NativeMappable {
    private final long address;
    public Traits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/traits.cuh. */
    public native long CppTrue();
}
