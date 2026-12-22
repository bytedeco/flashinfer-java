package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:231 (function). */
public final class set_uc_data_array implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_uc_data_array(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:231 */
    public static native void comm_mixed_comm_set_uc_data_array();
}
