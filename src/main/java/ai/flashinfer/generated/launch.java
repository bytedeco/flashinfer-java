package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2244 (function). */
public final class launch implements ai.flashinfer.NativeMappable {
    private final long address;
    public launch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/pcie_ipc_all_reduce.cuh:2244 */
    public static native void comm_pcie_ipc_all_reduce_launch();
    /** comm/allreduce_fusion_ws2_specialized.cuh:692 */
    public static native void comm_allreduce_fusion_ws2_specialized_launch();
    /** attention/mla_swa_sm90/launch.cuh:24 */
    public static native void attention_mla_swa_sm90_launch_launch();
}
