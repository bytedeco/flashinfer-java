package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:250 (function). */
public final class add_bf16x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public add_bf16x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:250 */
    public static native void comm_allreduce_fusion_ws2_specialized_add_bf16x2();
}
