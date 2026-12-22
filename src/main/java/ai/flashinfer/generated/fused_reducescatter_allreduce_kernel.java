package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:443 (function). */
public final class fused_reducescatter_allreduce_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public fused_reducescatter_allreduce_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:443 */
    public static native void comm_mixed_comm_decl_fused_reducescatter_allreduce_kernel();
    /** comm/mixed_comm.cuh:4689 */
    public static native void comm_mixed_comm_fused_reducescatter_allreduce_kernel();
}
