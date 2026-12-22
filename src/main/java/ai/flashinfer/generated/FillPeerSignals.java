package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:96 (function). */
public final class FillPeerSignals implements ai.flashinfer.NativeMappable {
    private final long address;
    public FillPeerSignals(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:96 */
    public static native void comm_ulysses_pcie_FillPeerSignals();
}
