package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1421 (function). */
public final class mxfp8_quant implements ai.flashinfer.NativeMappable {
    private final long address;
    public mxfp8_quant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1421 */
    public static native void comm_trtllm_allreduce_fusion_mxfp8_quant();
}
