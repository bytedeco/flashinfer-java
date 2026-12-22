package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:134 (function). */
public final class EnqueuePeerCopy implements ai.flashinfer.NativeMappable {
    private final long address;
    public EnqueuePeerCopy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:134 */
    public static native void comm_ulysses_pcie_EnqueuePeerCopy();
}
