package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:428 (function). */
public final class allgather_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public allgather_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:428 */
    public static native void comm_mixed_comm_decl_allgather_kernel();
    /** comm/mixed_comm.cuh:1839 */
    public static native void comm_mixed_comm_allgather_kernel();
}
