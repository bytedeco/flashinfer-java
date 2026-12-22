package ai.flashinfer.generated;

/** Generated from norm/fused_qk_rmsnorm_rope.cuh:183 (function). */
public final class quantize_fp8_e4m3 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quantize_fp8_e4m3(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_qk_rmsnorm_rope.cuh:183 */
    public static native void norm_fused_qk_rmsnorm_rope_quantize_fp8_e4m3();
}
