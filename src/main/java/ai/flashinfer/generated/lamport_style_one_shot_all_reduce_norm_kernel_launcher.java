package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:798 (function). */
public final class lamport_style_one_shot_all_reduce_norm_kernel_launcher implements ai.flashinfer.NativeMappable {
    private final long address;
    public lamport_style_one_shot_all_reduce_norm_kernel_launcher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:798 */
    public static native void comm_trtllm_allreduce_lamport_style_one_shot_all_reduce_norm_kernel_launcher();
}
