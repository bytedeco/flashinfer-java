package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/attention_plan.h:148 (class). */
public final class DeviceCaps implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeviceCaps(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long sm_count();
    /** Mapped field from attention/sparse_mla_sm120/execution/attention_plan.h. */
    public native long max_shared_bytes();
}
