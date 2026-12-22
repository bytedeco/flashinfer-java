package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:232 (function). */
public final class sanitize implements ai.flashinfer.NativeMappable {
    private final long address;
    public sanitize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:232 */
    public static native void comm_allreduce_fusion_ws2_specialized_sanitize();
}
