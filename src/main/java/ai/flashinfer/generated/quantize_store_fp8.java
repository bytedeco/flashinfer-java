package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:282 (function). */
public final class quantize_store_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_store_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:282 */
    public static native void norm_fused_qk_rmsnorm_rope_quantize_store_fp8();
}
