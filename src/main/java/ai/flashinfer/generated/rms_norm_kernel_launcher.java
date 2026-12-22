package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:534 (function). */
public final class rms_norm_kernel_launcher implements ai.flashinfer.NativeMappable {
    private final long address;
    public rms_norm_kernel_launcher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:534 */
    public static native void comm_trtllm_allreduce_rms_norm_kernel_launcher();
}
