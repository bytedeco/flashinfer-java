package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:1258 (function). */
public final class moefinalize_allreduce_fusion_kernel_oneshot_lamport implements ai.flashinfer.NativeMappable {
    private final long address;
    public moefinalize_allreduce_fusion_kernel_oneshot_lamport(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:1258 */
    public static native void comm_trtllm_moe_allreduce_fusion_moefinalize_allreduce_fusion_kernel_oneshot_lamport();
}
