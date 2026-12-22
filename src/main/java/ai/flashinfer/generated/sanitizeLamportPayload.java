package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:412 (function). */
public final class sanitizeLamportPayload implements ai.flashinfer.NativeMappable {
    private final long address;
    public sanitizeLamportPayload(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:412 */
    public static native void comm_trtllm_mnnvl_allreduce_sanitizeLamportPayload();
}
