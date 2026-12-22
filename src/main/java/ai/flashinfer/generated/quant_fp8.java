package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:919 (function). */
public final class quant_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quant_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:919 */
    public static native void comm_trtllm_mnnvl_allreduce_quant_fp8();
}
