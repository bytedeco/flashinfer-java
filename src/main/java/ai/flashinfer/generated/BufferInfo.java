package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:207 (class). */
public final class BufferInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public BufferInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long vm_buffer_size_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long ns_data_size_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long ns_signal_size_all();
    /** comm/mixed_comm_decl.cuh:210 */
    public static native void comm_mixed_comm_decl_BufferInfo();
}
