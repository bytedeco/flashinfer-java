package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1149 (function). */
public final class lamport_initialize_kernel_launcher implements ai.flashinfer.NativeMappable {
    private final long address;
    public lamport_initialize_kernel_launcher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1149 */
    public static native void comm_trtllm_allreduce_lamport_initialize_kernel_launcher();
}
