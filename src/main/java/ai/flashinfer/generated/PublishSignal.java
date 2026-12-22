package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:38 (function). */
public final class PublishSignal implements ai.flashinfer.NativeMappable {
    private final long address;
    public PublishSignal(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:38 */
    public static native void comm_ulysses_pcie_PublishSignal();
}
