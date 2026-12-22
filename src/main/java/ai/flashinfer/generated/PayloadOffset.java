package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:87 (function). */
public final class PayloadOffset implements ai.flashinfer.NativeMappable {
    private final long address;
    public PayloadOffset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:87 */
    public static native void comm_dcp_lse_reduce_PayloadOffset();
}
