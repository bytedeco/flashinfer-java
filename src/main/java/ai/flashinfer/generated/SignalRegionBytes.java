package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:83 (function). */
public final class SignalRegionBytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public SignalRegionBytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:83 */
    public static native void comm_dcp_lse_reduce_SignalRegionBytes();
}
