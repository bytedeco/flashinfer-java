package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:104 (function). */
public final class warp_idx_to_role implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_idx_to_role(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:104 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_warp_idx_to_role();
}
