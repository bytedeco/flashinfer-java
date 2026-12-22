package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:785 (function). */
public final class __fadd_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public __fadd_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:785 */
    public static native void comm_moe_alltoall_sentinel___fadd_rn();
    /** norm/fused_dit_layernorm.cuh:53 */
    public static native void norm_fused_dit_layernorm___fadd_rn();
}
