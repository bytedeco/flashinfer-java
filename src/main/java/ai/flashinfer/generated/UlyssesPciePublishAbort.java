package ai.flashinfer.generated;

/** Generated from comm/ulysses_pcie.cuh:92 (function). */
public final class UlyssesPciePublishAbort implements ai.flashinfer.NativeMappable {
    private final long address;
    public UlyssesPciePublishAbort(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_pcie.cuh:92 */
    public static native void comm_ulysses_pcie_UlyssesPciePublishAbort();
}
