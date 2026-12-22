package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/sm100_mla.hpp:60 (class). */
public final class MLA implements ai.flashinfer.NativeMappable {
    private final long address;
    public MLA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/device/sm100_mla.hpp. */
    public native long fmha_params();
    /** Mapped field from attention/blackwell/device/sm100_mla.hpp. */
    public native long reduction_params();
}
