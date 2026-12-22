package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:645 (function). */
public final class receive_token_slot implements ai.flashinfer.NativeMappable {
    private final long address;
    public receive_token_slot(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:645 */
    public static native void comm_moe_alltoall_sentinel_receive_token_slot();
}
