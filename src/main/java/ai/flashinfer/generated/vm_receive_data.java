package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:140 (function). */
public final class vm_receive_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public vm_receive_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:140 */
    public static native void comm_mixed_comm_vm_receive_data();
}
