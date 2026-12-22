package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/kernel.cuh:21 (class). */
public final class TmaParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public TmaParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/kernel.cuh. */
    public native long shape_q();
    /** Mapped field from attention/mla_swa_sm90/kernel.cuh. */
    public native long tma_q();
    /** Mapped field from attention/mla_swa_sm90/kernel.cuh. */
    public native long shape_k();
    /** Mapped field from attention/mla_swa_sm90/kernel.cuh. */
    public native long tma_k();
}
