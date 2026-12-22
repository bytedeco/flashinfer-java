package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:438 (function). */
public final class fused_allreduce_allgather_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_allreduce_allgather_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:438 */
    public static native void comm_mixed_comm_decl_fused_allreduce_allgather_kernel();
    /** comm/mixed_comm.cuh:3418 */
    public static native void comm_mixed_comm_fused_allreduce_allgather_kernel();
}
