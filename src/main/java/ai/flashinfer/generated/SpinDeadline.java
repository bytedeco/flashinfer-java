package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:207 (class). */
public final class SpinDeadline implements ai.flashinfer.NativeMappable {
    private final long address;
    public SpinDeadline(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long spins();
    /** comm/allreduce_fusion_ws2_specialized.cuh:211 */
    public static native void comm_allreduce_fusion_ws2_specialized_SpinDeadline();
}
