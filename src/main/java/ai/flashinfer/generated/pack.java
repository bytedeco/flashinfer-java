package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_reduce_scatter.cuh:149 (function). */
public final class pack implements ai.flashinfer.NativeMappable {
    private final long address;
    public pack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_reduce_scatter.cuh:149 */
    public static native void comm_pcie_ipc_reduce_scatter_pack();
    /** fused_qk_norm_rope.cuh:54 */
    public static native void fused_qk_norm_rope_pack();
    /** fused_qk_norm_rope.cuh:62 */
    public static native void fused_qk_norm_rope_pack_2();
}
