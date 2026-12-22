package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:175 (function). */
public final class composition implements ai.flashinfer.NativeMappable {
    private final long address;
    public composition(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:175 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_composition();
    /** attention/blackwell/kernel/gather_tensor.hpp:186 */
    public static native void attention_blackwell_kernel_gather_tensor_composition();
    /** attention/blackwell/collective/fmha_common.hpp:89 */
    public static native void attention_blackwell_collective_fmha_common_composition();
    /** mamba/kernel_checkpointing_ssu_common.cuh:267 */
    public static native void mamba_kernel_checkpointing_ssu_common_composition();
    /** mamba/kernel_checkpointing_ssu_common.cuh:328 */
    public static native void mamba_kernel_checkpointing_ssu_common_composition_2();
}
