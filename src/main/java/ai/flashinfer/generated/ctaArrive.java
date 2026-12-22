package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:304 (function). */
public final class ctaArrive implements ai.flashinfer.NativeMappable {
    private final long address;
    public ctaArrive(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:304 */
    public static native void comm_trtllm_mnnvl_allreduce_ctaArrive();
}
