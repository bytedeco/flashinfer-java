package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:654 (function). */
public final class slot_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public slot_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:654 */
    public static native void comm_allreduce_fusion_ws2_specialized_slot_bytes();
}
