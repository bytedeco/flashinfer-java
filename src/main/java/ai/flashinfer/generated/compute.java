package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1810 (function). */
public final class compute implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1810 */
    public static native void attention_blackwell_kernel_sm100_fmha_mla_tma_warpspecialized_compute();
    /** norm/ln_silu_headers.cuh:1015 */
    public static native void norm_ln_silu_headers_compute();
    /** norm/ln_silu_headers.cuh:1196 */
    public static native void norm_ln_silu_headers_compute_2();
    /** norm/ln_silu_headers.cuh:1250 */
    public static native void norm_ln_silu_headers_compute_3();
}
