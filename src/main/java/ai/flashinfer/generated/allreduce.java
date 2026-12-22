package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:441 (function). */
public final class allreduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public allreduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:441 */
    public static native void comm_vllm_custom_all_reduce_allreduce();
    /** comm/trtllm_allreduce.cuh:605 */
    public static native void comm_trtllm_allreduce_allreduce();
    /** comm/trtllm_allreduce.cuh:666 */
    public static native void comm_trtllm_allreduce_allreduce_2();
    /** norm/ln_silu_headers.cuh:693 */
    public static native void norm_ln_silu_headers_allreduce();
    /** norm/ln_silu_headers.cuh:854 */
    public static native void norm_ln_silu_headers_allreduce_2();
    /** norm/ln_silu_headers.cuh:894 */
    public static native void norm_ln_silu_headers_allreduce_3();
}
