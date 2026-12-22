package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:269 (function). */
public final class probe_ready implements ai.flashinfer.NativeMappable {
    private final long address;
    public probe_ready(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:269 */
    public static native void comm_allreduce_fusion_ws2_specialized_probe_ready();
}
