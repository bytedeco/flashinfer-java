package ai.flashinfer.generated;

/** Generated from comm/dcp_lse_reduce.cuh:113 (function). */
public final class to_f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public to_f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/dcp_lse_reduce.cuh:113 */
    public static native void comm_dcp_lse_reduce_to_f32();
    /** comm/dcp_lse_reduce.cuh:119 */
    public static native void comm_dcp_lse_reduce_to_f32_2();
    /** comm/dcp_lse_reduce.cuh:125 */
    public static native void comm_dcp_lse_reduce_to_f32_3();
}
