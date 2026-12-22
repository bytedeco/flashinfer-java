package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:438 (function). */
public final class loadPackedVolatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public loadPackedVolatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:438 */
    public static native void comm_trtllm_mnnvl_allreduce_loadPackedVolatile();
}
