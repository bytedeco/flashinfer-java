package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:224 (function). */
public final class apply_batch implements ai.flashinfer.NativeMappable {
    private final long address;
    public apply_batch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:224 */
    public static native void attention_blackwell_kernel_sm100_fmha_gen_kernel_warpspecialized_apply_batch();
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:173 */
    public static native void attention_blackwell_kernel_sm100_fmha_fwd_kernel_tma_warpspecialized_apply_batch();
}
