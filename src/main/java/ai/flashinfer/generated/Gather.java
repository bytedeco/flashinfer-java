package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:803 (class). */
public final class Gather implements ai.flashinfer.NativeMappable {
    private final long address;
    public Gather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long pages_per_tile();
}
