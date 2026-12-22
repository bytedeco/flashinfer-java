package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:423 (function). */
public final class allreduce_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:423 */
    public static native void comm_mixed_comm_decl_allreduce_kernel();
    /** comm/mixed_comm.cuh:1414 */
    public static native void comm_mixed_comm_allreduce_kernel();
}
