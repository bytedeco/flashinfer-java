package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:393 (function). */
public final class bulk_load implements ai.flashinfer.NativeMappable {
    private final long address;
    public bulk_load(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:393 */
    public static native void comm_allreduce_fusion_ws2_specialized_bulk_load();
}
