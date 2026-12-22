package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1090 (class). */
public final class SyncComm implements ai.flashinfer.NativeMappable {
    private final long address;
    public SyncComm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long flag_value();
    /** comm/trtllm_allreduce_fusion.cuh:1093 */
    public static native void comm_trtllm_allreduce_fusion_SyncComm();
}
