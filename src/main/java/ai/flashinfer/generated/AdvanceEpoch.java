package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:55 (function). */
public final class AdvanceEpoch implements ai.flashinfer.NativeMappable {
    private final long address;
    public AdvanceEpoch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:55 */
    public static native void comm_ulysses_pcie_AdvanceEpoch();
}
