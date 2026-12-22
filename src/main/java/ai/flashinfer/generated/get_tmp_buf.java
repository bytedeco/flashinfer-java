package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:239 (function). */
public final class get_tmp_buf implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_tmp_buf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:239 */
    public static native void comm_vllm_custom_all_reduce_get_tmp_buf();
}
