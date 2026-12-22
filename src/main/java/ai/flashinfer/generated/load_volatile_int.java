package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:205 (function). */
public final class load_volatile_int implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_volatile_int(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:205 */
    public static native void comm_moe_alltoall_sentinel_load_volatile_int();
}
