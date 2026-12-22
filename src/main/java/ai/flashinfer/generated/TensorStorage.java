package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:229 (class). */
public final class TensorStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public TensorStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long epilogue();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long mainloop();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long collective();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long thread();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long pipeline();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp. */
    public native long pipeline_2();
}
