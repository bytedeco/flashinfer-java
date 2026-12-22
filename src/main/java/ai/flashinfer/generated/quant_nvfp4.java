package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:1017 (function). */
public final class quant_nvfp4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public quant_nvfp4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:1017 */
    public static native void comm_trtllm_mnnvl_allreduce_quant_nvfp4();
}
