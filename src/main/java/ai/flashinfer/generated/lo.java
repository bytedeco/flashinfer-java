package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:235 (function). */
public final class lo implements ai.flashinfer.NativeMappable {
    private final long address;
    public lo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:235 */
    public static native void comm_allreduce_fusion_ws2_specialized_lo();
}
