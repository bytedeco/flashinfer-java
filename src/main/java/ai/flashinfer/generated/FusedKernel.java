package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:177 (function). */
public final class FusedKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:177 */
    public static native void comm_dcp_lse_reduce_FusedKernel();
}
