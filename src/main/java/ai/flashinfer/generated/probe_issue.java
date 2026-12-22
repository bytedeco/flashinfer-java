package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:262 (function). */
public final class probe_issue implements ai.flashinfer.NativeMappable {
    private final long address;
    public probe_issue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:262 */
    public static native void comm_allreduce_fusion_ws2_specialized_probe_issue();
}
