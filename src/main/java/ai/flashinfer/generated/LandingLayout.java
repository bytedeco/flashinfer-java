package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:127 (class). */
public final class LandingLayout implements ai.flashinfer.NativeMappable {
    private final long address;
    public LandingLayout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long payload_offset();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long scale_offset();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long weights_offset();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ids_offset();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long ids_set_bytes();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long combine_offset();
}
