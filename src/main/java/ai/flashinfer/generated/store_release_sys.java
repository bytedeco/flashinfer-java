package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:92 (function). */
public final class store_release_sys implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_release_sys(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:92 */
    public static native void comm_dcp_lse_reduce_store_release_sys();
}
