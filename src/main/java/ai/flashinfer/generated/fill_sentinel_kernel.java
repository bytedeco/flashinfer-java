package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:640 (function). */
public final class fill_sentinel_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public fill_sentinel_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:640 */
    public static native void comm_allreduce_fusion_ws2_specialized_fill_sentinel_kernel();
}
