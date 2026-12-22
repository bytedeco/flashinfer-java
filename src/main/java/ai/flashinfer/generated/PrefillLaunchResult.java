package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/prefill_result.h:8 (class). */
public final class PrefillLaunchResult implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillLaunchResult(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/prefill_result.h. */
    public native long supported();
    /** Mapped field from attention/sparse_mla_sm120/execution/prefill_result.h. */
    public native long error();
}
