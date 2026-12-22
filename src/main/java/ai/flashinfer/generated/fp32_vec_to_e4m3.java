package ai.flashinfer.generated;

/** Generated from math.cuh:102 (function). */
public final class fp32_vec_to_e4m3 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32_vec_to_e4m3(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:102 */
    public static native void math_fp32_vec_to_e4m3();
    /** math.cuh:125 */
    public static native void math_fp32_vec_to_e4m3_2();
    /** math.cuh:127 */
    public static native void math_fp32_vec_to_e4m3_3();
    /** norm/fused_dit_layernorm.cuh:220 */
    public static native void norm_fused_dit_layernorm_fp32_vec_to_e4m3();
}
