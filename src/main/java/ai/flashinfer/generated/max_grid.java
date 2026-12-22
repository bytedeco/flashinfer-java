package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:675 (function). */
public final class max_grid implements ai.flashinfer.NativeMappable {
    private final long address;
    public max_grid(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:675 */
    public static native void comm_allreduce_fusion_ws2_specialized_max_grid();
}
