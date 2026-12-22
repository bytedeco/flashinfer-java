package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce.cuh:598 (class). */
public final class Reducer implements ai.flashinfer.NativeMappable {
    private final long address;
    public Reducer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long sum_vec();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long sum_vec_2();
    /** Mapped field from comm/trtllm_allreduce.cuh. */
    public native long sum_vec_3();
    /** norm/ln_silu_headers.cuh:677 */
    public static native void norm_ln_silu_headers_Reducer();
    /** norm/ln_silu_headers.cuh:839 */
    public static native void norm_ln_silu_headers_Reducer_2();
    /** norm/ln_silu_headers.cuh:885 */
    public static native void norm_ln_silu_headers_Reducer_3();
}
