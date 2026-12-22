package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:68 (function). */
public final class UlyssesPcieBarrierBody implements ai.flashinfer.NativeMappable {
    private final long address;
    public UlyssesPcieBarrierBody(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:68 */
    public static native void comm_ulysses_pcie_UlyssesPcieBarrierBody();
}
