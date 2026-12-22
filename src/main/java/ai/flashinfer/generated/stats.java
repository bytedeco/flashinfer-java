package ai.flashinfer.generated;

/** Generated from norm/ln_fwd_silu_kernel.cuh:126 (function). */
public final class stats implements ai.flashinfer.NativeMappable {
    private final long address;
    public stats(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/ln_fwd_silu_kernel.cuh:126 */
    public static native void norm_ln_fwd_silu_kernel_stats();
}
