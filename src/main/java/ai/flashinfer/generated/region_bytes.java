package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:656 (function). */
public final class region_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public region_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:656 */
    public static native void comm_allreduce_fusion_ws2_specialized_region_bytes();
}
