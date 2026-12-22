package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:97 (class). */
public final class FwdParam implements ai.flashinfer.NativeMappable {
    private final long address;
    public FwdParam(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long batch_size();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long num_rows();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long epsilon();
    /** Mapped field from norm/fused_dit_layernorm.cuh. */
    public native long n();
    /** norm/fused_dit_layernorm.cuh:119 */
    public static native void norm_fused_dit_layernorm_FwdParam();
}
