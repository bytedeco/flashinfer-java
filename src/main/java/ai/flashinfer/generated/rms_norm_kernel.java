package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:388 (function). */
public final class rms_norm_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public rms_norm_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:388 */
    public static native void comm_trtllm_allreduce_rms_norm_kernel();
}
