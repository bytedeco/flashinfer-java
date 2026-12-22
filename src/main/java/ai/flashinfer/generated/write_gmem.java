package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:219 (function). */
public final class write_gmem implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_gmem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm_decl.cuh:219 */
    public static native void comm_mixed_comm_decl_write_gmem();
}
