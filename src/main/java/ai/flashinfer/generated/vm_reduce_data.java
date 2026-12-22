package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:147 (function). */
public final class vm_reduce_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public vm_reduce_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:147 */
    public static native void comm_mixed_comm_vm_reduce_data();
    /** comm/mixed_comm.cuh:192 */
    public static native void comm_mixed_comm_vm_reduce_data_2();
}
