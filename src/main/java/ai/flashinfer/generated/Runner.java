package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:35 (class). */
public final class Runner implements ai.flashinfer.NativeMappable {
    private final long address;
    public Runner(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mTileTokensDim();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mTileTokensDim_2();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mUsePerTokenScalingGemm1();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mUsePerTokenScalingGemm2();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mUsePerChannelScalingGemm1();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mUsePerChannelScalingGemm2();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mPermuteGemm1();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long mGemm2();
    /** trtllm/fused_moe/runner.h:150 */
    public static native void trtllm_fused_moe_runner_Runner();
    /** trtllm/fused_moe/runner.h:151 */
    public static native void trtllm_fused_moe_runner_Runner_2();
    /** trtllm/fused_moe/runner.h:243 */
    public static native void trtllm_fused_moe_runner_Runner_3();
    /** trtllm/fused_moe/runner.h:300 */
    public static native void trtllm_fused_moe_runner_Runner_4();
}
