package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:395 (class). */
public final class WireVector implements ai.flashinfer.NativeMappable {
    private final long address;
    public WireVector(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long is_payload();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long region_offset();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long row_bytes();
    /** Mapped field from comm/moe_alltoall_sentinel.cuh. */
    public native long offset_in_row();
}
