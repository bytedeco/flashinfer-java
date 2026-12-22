package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2260 (function). */
public final class cudaLaunchKernelEx implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaLaunchKernelEx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2260 */
    public static native void comm_pcie_ipc_all_reduce_cudaLaunchKernelEx();
    /** comm/allreduce_fusion_ws2_specialized.cuh:728 */
    public static native void comm_allreduce_fusion_ws2_specialized_cudaLaunchKernelEx();
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1815 */
    public static native void attention_prims_ts_q_token_kv_block_sparse_metadata_cudaLaunchKernelEx();
    /** attention/mla_swa_sm90/launch.cuh:106 */
    public static native void attention_mla_swa_sm90_launch_cudaLaunchKernelEx();
    /** fused_moe/hash_topk.cuh:194 */
    public static native void fused_moe_hash_topk_cudaLaunchKernelEx();
    /** fused_moe/hash_topk.cuh:196 */
    public static native void fused_moe_hash_topk_cudaLaunchKernelEx_2();
    /** top_p_renorm_specialized.cuh:734 */
    public static native void top_p_renorm_specialized_cudaLaunchKernelEx();
}
