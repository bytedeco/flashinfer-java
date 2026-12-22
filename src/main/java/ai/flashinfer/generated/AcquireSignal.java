package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:42 (function). */
public final class AcquireSignal implements ai.flashinfer.NativeMappable {
    private final long address;
    public AcquireSignal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:42 */
    public static native void comm_ulysses_pcie_AcquireSignal();
}
