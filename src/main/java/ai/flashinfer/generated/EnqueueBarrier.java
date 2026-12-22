package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:110 (function). */
public final class EnqueueBarrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public EnqueueBarrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:110 */
    public static native void comm_ulysses_pcie_EnqueueBarrier();
}
