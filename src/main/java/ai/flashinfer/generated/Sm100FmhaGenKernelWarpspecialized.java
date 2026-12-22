package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:71 (class). */
public final class Sm100FmhaGenKernelWarpspecialized implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100FmhaGenKernelWarpspecialized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp. */
    public native long tmem_base_ptr();
}
