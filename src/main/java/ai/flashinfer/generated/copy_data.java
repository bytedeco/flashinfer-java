package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:23 (function). */
public final class copy_data implements ai.flashinfer.NativeMappable {
    private final long address;
    public copy_data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:23 */
    public static native void comm_mixed_comm_copy_data();
}
