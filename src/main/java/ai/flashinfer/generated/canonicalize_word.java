package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:308 (function). */
public final class canonicalize_word implements ai.flashinfer.NativeMappable {
    private final long address;
    public canonicalize_word(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:308 */
    public static native void comm_moe_alltoall_sentinel_canonicalize_word();
}
