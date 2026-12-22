package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:277 (function). */
public final class reset_vm_buffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public reset_vm_buffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:277 */
    public static native void comm_mixed_comm_decl_reset_vm_buffer();
}
