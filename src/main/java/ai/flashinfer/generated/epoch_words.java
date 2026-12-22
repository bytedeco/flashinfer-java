package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:664 (function). */
public final class epoch_words implements ai.flashinfer.NativeMappable {
    private final long address;
    public epoch_words(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:664 */
    public static native void comm_allreduce_fusion_ws2_specialized_epoch_words();
}
