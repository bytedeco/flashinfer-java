package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:153 (function). */
public final class send_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public send_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:153 */
    public static native void comm_dcp_lse_reduce_send_row();
}
