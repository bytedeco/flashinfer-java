package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:366 (function). */
public final class mbar_expect_tx implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_expect_tx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/allreduce_fusion_ws2_specialized.cuh:366 */
    public static native void comm_allreduce_fusion_ws2_specialized_mbar_expect_tx();
}
