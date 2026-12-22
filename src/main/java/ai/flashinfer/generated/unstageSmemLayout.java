package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:172 (function). */
public final class unstageSmemLayout implements ai.flashinfer.NativeMappable {
    private final long address;
    public unstageSmemLayout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:172 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_unstageSmemLayout();
    /** attention/blackwell/collective/fmha_common.hpp:86 */
    public static native void attention_blackwell_collective_fmha_common_unstageSmemLayout();
}
