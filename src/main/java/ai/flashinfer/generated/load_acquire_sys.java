package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:96 (function). */
public final class load_acquire_sys implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_acquire_sys(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:96 */
    public static native void comm_dcp_lse_reduce_load_acquire_sys();
}
