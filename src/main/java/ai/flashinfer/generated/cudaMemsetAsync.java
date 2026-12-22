package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:673 (function). */
public final class cudaMemsetAsync implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaMemsetAsync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:673 */
    public static native void comm_allreduce_fusion_ws2_specialized_cudaMemsetAsync();
}
