package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:103 (class). */
public final class PipelineStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public PipelineStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp. */
    public native long tmem_base_ptr();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp. */
    public native long tmem_base_ptr_2();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp. */
    public native long epilogue();
    /** Mapped field from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp. */
    public native long mainloop();
}
