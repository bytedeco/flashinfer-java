package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1646 (function). */
public final class allreduce_fusion_kernel_oneshot_lamport implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_fusion_kernel_oneshot_lamport(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1646 */
    public static native void comm_trtllm_allreduce_fusion_allreduce_fusion_kernel_oneshot_lamport();
}
