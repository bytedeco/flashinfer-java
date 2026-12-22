package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:746 (function). */
public final class update implements ai.flashinfer.NativeMappable {
    private final long address;
    public update(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:746 */
    public static native void comm_trtllm_moe_allreduce_fusion_update();
    /** comm/trtllm_allreduce_fusion.cuh:1106 */
    public static native void comm_trtllm_allreduce_fusion_update();
    /** comm/trtllm_allreduce_fusion.cuh:1150 */
    public static native void comm_trtllm_allreduce_fusion_update_2();
    /** comm/trtllm_allreduce_fusion.cuh:1264 */
    public static native void comm_trtllm_allreduce_fusion_update_3();
    /** attention/hopper/attention_updater.cuh:151 */
    public static native void attention_hopper_attention_updater_update();
    /** attention/hopper/attention_updater.cuh:180 */
    public static native void attention_hopper_attention_updater_update_2();
    /** attention/blackwell/device/sm100_mla.hpp:237 */
    public static native void attention_blackwell_device_sm100_mla_update();
    /** attention/blackwell/device/fmha.hpp:172 */
    public static native void attention_blackwell_device_fmha_update();
}
