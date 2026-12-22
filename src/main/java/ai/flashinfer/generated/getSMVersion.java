package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:573 (function). */
public final class getSMVersion implements ai.flashinfer.NativeMappable {
    private final long address;
    public getSMVersion(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:573 */
    public static native void comm_trtllm_allreduce_fusion_getSMVersion();
    /** trtllm/common.h:82 */
    public static native void trtllm_common_getSMVersion();
    /** trtllm/common/cudaUtils.h:285 */
    public static native void trtllm_common_cudaUtils_getSMVersion();
}
