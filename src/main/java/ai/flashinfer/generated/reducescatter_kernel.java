package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:433 (function). */
public final class reducescatter_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public reducescatter_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:433 */
    public static native void comm_mixed_comm_decl_reducescatter_kernel();
    /** comm/mixed_comm.cuh:2273 */
    public static native void comm_mixed_comm_reducescatter_kernel();
}
