package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:935 (function). */
public final class quant_per_token_group_fp8_packed implements ai.flashinfer.NativeMappable {
    private final long address;
    public quant_per_token_group_fp8_packed(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:935 */
    public static native void comm_trtllm_mnnvl_allreduce_quant_per_token_group_fp8_packed();
}
