package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:400 (function). */
public final class epilogue implements ai.flashinfer.NativeMappable {
    private final long address;
    public epilogue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:400 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_epilogue();
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1691 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_epilogue();
}
