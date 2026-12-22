package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:296 (function). */
public final class buffer_info implements ai.flashinfer.NativeMappable {
    private final long address;
    public buffer_info(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:296 */
    public static native void comm_mixed_comm_buffer_info();
}
