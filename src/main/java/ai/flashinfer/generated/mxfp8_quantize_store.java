package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:900 (function). */
public final class mxfp8_quantize_store implements ai.flashinfer.NativeMappable {
    private final long address;
    public mxfp8_quantize_store(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:900 */
    public static native void comm_trtllm_allreduce_fusion_mxfp8_quantize_store();
}
