package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:118 (function). */
public final class EnqueueAbort implements ai.flashinfer.NativeMappable {
    private final long address;
    public EnqueueAbort(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:118 */
    public static native void comm_ulysses_pcie_EnqueueAbort();
}
