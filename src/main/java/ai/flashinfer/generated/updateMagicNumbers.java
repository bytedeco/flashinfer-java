package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/IntFastDiv.h:63 (function). */
public final class updateMagicNumbers implements ai.flashinfer.NativeMappable {
    private final long address;
    public updateMagicNumbers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/IntFastDiv.h:63 */
    public static native void trtllm_fused_moe_IntFastDiv_updateMagicNumbers();
    /** norm/fused_qk_rmsnorm_rope.cuh:71 */
    public static native void norm_fused_qk_rmsnorm_rope_updateMagicNumbers();
}
