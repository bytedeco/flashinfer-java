package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/IntFastDiv.h:32 (class). */
public final class IntFastDiv implements ai.flashinfer.NativeMappable {
    private final long address;
    public IntFastDiv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mDivisor();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mMagicM();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mMagicS();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mAddSign();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long p();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mDivisor_2();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mMagicM_2();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mMagicS_2();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long mAddSign_2();
    /** Mapped field from trtllm/fused_moe/IntFastDiv.h. */
    public native long p_2();
    /** trtllm/fused_moe/IntFastDiv.h:36 */
    public static native void trtllm_fused_moe_IntFastDiv_IntFastDiv();
    /** trtllm/fused_moe/IntFastDiv.h:38 */
    public static native void trtllm_fused_moe_IntFastDiv_IntFastDiv_2();
    /** norm/fused_qk_rmsnorm_rope.cuh:50 */
    public static native void norm_fused_qk_rmsnorm_rope_IntFastDiv();
    /** norm/fused_qk_rmsnorm_rope.cuh:51 */
    public static native void norm_fused_qk_rmsnorm_rope_IntFastDiv_2();
}
