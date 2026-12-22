package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:132 (function). */
public final class sanitize_lse implements ai.flashinfer.NativeMappable {
    private final long address;
    public sanitize_lse(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:132 */
    public static native void comm_dcp_lse_reduce_sanitize_lse();
}
