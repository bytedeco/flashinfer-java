package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:85 (function). */
public final class UlyssesPcieBarrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public UlyssesPcieBarrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:85 */
    public static native void comm_ulysses_pcie_UlyssesPcieBarrier();
}
