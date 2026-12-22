package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:275 (function). */
public final class to_float implements ai.flashinfer.NativeMappable {
    private final long address;
    public to_float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:275 */
    public static native void comm_pcie_ipc_all_reduce_to_float();
    /** comm/pcie_ipc_all_reduce.cuh:277 */
    public static native void comm_pcie_ipc_all_reduce_to_float_2();
    /** comm/pcie_ipc_all_reduce.cuh:278 */
    public static native void comm_pcie_ipc_all_reduce_to_float_3();
    /** comm/pcie_ipc_reduce_scatter.cuh:113 */
    public static native void comm_pcie_ipc_reduce_scatter_to_float();
    /** comm/pcie_ipc_reduce_scatter.cuh:119 */
    public static native void comm_pcie_ipc_reduce_scatter_to_float_2();
    /** comm/pcie_ipc_reduce_scatter.cuh:125 */
    public static native void comm_pcie_ipc_reduce_scatter_to_float_3();
    /** attention/sparse_mla_sm120/arch/common.cuh:46 */
    public static native void attention_sparse_mla_sm120_arch_common_to_float();
    /** fused_qk_norm_rope.cuh:55 */
    public static native void fused_qk_norm_rope_to_float();
    /** fused_qk_norm_rope.cuh:63 */
    public static native void fused_qk_norm_rope_to_float_2();
}
