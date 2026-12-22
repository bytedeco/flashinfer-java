package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:1452 (function). */
public final class configurationSupported implements ai.flashinfer.NativeMappable {
    private final long address;
    public configurationSupported(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce.cuh:1452 */
    public static native void comm_trtllm_allreduce_configurationSupported();
}
